package enemy;

public class BossEnemy extends Enemy {

    public BossEnemy(double x, double y, int wave) {
        super(x, y, 0.4 + wave * 0.03); // медленнее обычных, но ускоряется с волнами

        int bossHp = 800 + wave * 50;
        setMaxHp(bossHp);
        setHp(bossHp);
    }

    @Override
    public double getSize() {
        return 65; // босс в 2 раза больше обычного
    }
}
