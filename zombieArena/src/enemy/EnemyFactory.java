package enemy;

import java.util.Random;

public class EnemyFactory {

    private Random random = new Random();

    // СТАРЫЙ МЕТОД — оставляем, чтобы игра не сломалась
    public Enemy createEnemy(int mapWidth, int mapHeight) {
        return createEnemy(mapWidth, mapHeight, 1); // по умолчанию wave = 1
    }

    // НОВЫЙ МЕТОД — поддерживает WAVE
    public Enemy createEnemy(int mapWidth, int mapHeight, int wave) {

        // появление по краям карты
        int side = random.nextInt(4);

        double x = 0, y = 0;

        switch (side) {
            case 0 -> { x = 0; y = random.nextInt(mapHeight); }
            case 1 -> { x = mapWidth; y = random.nextInt(mapHeight); }
            case 2 -> { x = random.nextInt(mapWidth); y = 0; }
            case 3 -> { x = random.nextInt(mapWidth); y = mapHeight; }
        }

        // --- Усиление врагов ---
        double speed = 0.6 + wave * 0.05;  // каждую волну +0.05 скорости
        int hp = 100 + wave * 10;          // каждую волну +10 HP

        Enemy e = new Enemy(x, y, speed);
        e.setMaxHp(hp);
        e.setHp(hp);

        return e;
    }

    public Enemy createBossEnemy(int mapWidth, int mapHeight, int wave) {

        int side = random.nextInt(4);
        double x = 0, y = 0;

        switch (side) {
            case 0 -> { x = 0; y = random.nextInt(mapHeight); }
            case 1 -> { x = mapWidth; y = random.nextInt(mapHeight); }
            case 2 -> { x = random.nextInt(mapWidth); y = 0; }
            case 3 -> { x = random.nextInt(mapWidth); y = mapHeight; }
        }

        return new BossEnemy(x, y, wave);
    }

}
