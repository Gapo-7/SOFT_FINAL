package player;

import bullet.Bullet;
import weapon.ShootingStrategy;
import weapon.PistolStrategy;

import java.util.List;

public class Player {
    private double x;
    private double y;
    private double speed;
    private double size;

    private double dirX = 1;
    private double dirY = 0;
    private int hp = 100;
    private int maxHp = 100;

    private long lastShotTime = 0;
    private long shootCooldown = 300; // пистолет = 0.3 сек


    private ShootingStrategy weaponStrategy;

    protected Player(double x, double y, double speed, double size, ShootingStrategy weapon) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.size = size;
        this.weaponStrategy = weapon;
    }



    public double getX() { return x; }
    public double getY() { return y; }
    public double getSpeed() { return speed; }
    public double getSize() { return size; }

    public double getDirX() { return dirX; }
    public double getDirY() { return dirY; }

    public int getHp() { return hp; }
    public int getMaxHp() { return maxHp; }


    public void setDirection(double dx, double dy) {
        this.dirX = dx;
        this.dirY = dy;
    }


    public void setX(double x) { this.x = x; }
    public void setY(double y) { this.y = y; }

    // смена оружия
    public void setWeaponStrategy(ShootingStrategy strategy) {
        this.weaponStrategy = strategy;
    }

    public void move(double dx, double dy) {
        this.x += dx * speed;
        this.y += dy * speed;
    }

    public void shoot(List<Bullet> bullets) {
        weaponStrategy.shoot(this, bullets);
        long now = System.currentTimeMillis();
        if (now - lastShotTime < shootCooldown) return; // слишком рано

        lastShotTime = now; // обновляем таймер

        weaponStrategy.shoot(this, bullets);
    }

    public void takeDamage(int dmg) {
        hp -= dmg;
        if (hp < 0) hp = 0;
    }

    public boolean isDead() {
        return hp <= 0;
    }
}
