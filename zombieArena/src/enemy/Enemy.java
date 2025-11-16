package enemy;

public class Enemy {

    private double x;
    private double y;
    private double speed;
    private double size = 30;

    private int hp = 100;
    private int maxHp = 100;

    private int burnTicks = 0;
    private double burnDamage = 0.6;

    private int poisonTicks = 0;
    private double poisonDamage = 0.4;

    private boolean dead = false;


    public Enemy(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        this.speed = speed;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public double getSize() { return size; }
    public int getHp() { return hp; }
    public int getMaxHp() { return maxHp; }

    public boolean isDead() { return dead; }

    public boolean isBurning() { return burnTicks > 0; }
    public boolean isPoisoned() { return poisonTicks > 0; }


    // --- APPLY EFFECTS ---

    public void applyBurn() {
        burnTicks = 60;       // горит 1 сек
    }

    public void applyPoison() {
        poisonTicks = 120;    // 2 сек
    }


    // --- TAKE BULLET DAMAGE ---

    public void takeDamage(int dmg) {
        hp -= dmg;
        if (hp <= 0) dead = true;
    }
    public void setHp(int hp) { this.hp = hp; }
    public void setMaxHp(int hp) { this.maxHp = hp; }



    // --- UPDATE ---

    public void update(double playerX, double playerY) {

        // === movement ===
        double dx = playerX - x;
        double dy = playerY - y;
        double len = Math.sqrt(dx*dx + dy*dy);

        if (len > 0) {
            x += (dx / len) * speed;
            y += (dy / len) * speed;
        }

        // === burn damage (DoT) ===
        if (burnTicks > 0) {
            hp -= burnDamage;
            burnTicks--;
        }

        // === poison damage (DoT) ===
        if (poisonTicks > 0) {
            hp -= poisonDamage;
            poisonTicks--;
        }

        // === death ===
        if (hp <= 0) dead = true;
    }
}
