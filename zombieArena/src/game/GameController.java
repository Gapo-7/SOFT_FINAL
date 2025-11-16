package game;

import bullet.Bullet;
import bullet.FireBullet;
import bullet.PoisonBullet;
import enemy.Enemy;
import enemy.EnemyFactory;
import observer.EventManager;
import observer.GameEvent;
import player.Player;
import player.PlayerBuilder;
import ui.HUD;
import weapon.*;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.List;

public class GameController {

    private Player player;
    private List<Enemy> enemies = new ArrayList<>();
    private List<Bullet> bullets = new ArrayList<>();

    private EnemyFactory factory = new EnemyFactory();

    private boolean gameOver = false;

    private HUD hud;
    private EventManager eventManager;

    // ===== WAVE SYSTEM =====
    private int wave = 1;

    private int enemiesToSpawn = 5;
    private int enemiesSpawned = 0;

    private boolean waveInProgress = true;
    private long lastSpawnTime = 0;
    private long waveStartTime = 0;


    public GameController() {
        eventManager = new EventManager();
        hud = new HUD();
        eventManager.subscribe(hud);

        restartGame();
    }

    public boolean isGameOver() {
        return gameOver;
    }


    // ============================================================
    //                          RESTART
    // ============================================================
    public void restartGame() {

        player = new PlayerBuilder()
                .setX(400)
                .setY(300)
                .setWeapon(new PistolStrategy())
                .build();

        enemies.clear();
        bullets.clear();

        gameOver = false;

        wave = 1;
        enemiesToSpawn = 5;
        enemiesSpawned = 0;
        waveInProgress = true;

        lastSpawnTime = System.currentTimeMillis();
        waveStartTime = System.currentTimeMillis();

        hud.setPlayerHp(player.getHp(), player.getMaxHp());
    }


    // ============================================================
    //                          UPDATE
    // ============================================================
    public void update(boolean up, boolean down, boolean left, boolean right,
                       double width, double height) {

        if (gameOver) return;

        // ---------- PLAYER MOVEMENT ----------
        double dx = 0, dy = 0;

        if (up) dy -= 1;
        if (down) dy += 1;
        if (left) dx -= 1;
        if (right) dx += 1;

        if (dx != 0 || dy != 0) {
            double len = Math.sqrt(dx * dx + dy * dy);
            dx /= len;
            dy /= len;
            player.setDirection(dx, dy);
        }

        player.move(dx, dy);


        // ============================================================
        //                     WAVE SPAWN LOGIC
        // ============================================================

        if (!waveInProgress) {
            // Ждём 3 секунды
            if (System.currentTimeMillis() - waveStartTime > 3000) {
                wave++;
                enemiesToSpawn = 5 + (wave - 1) * 3;  // каждая волна +3 врага
                enemiesSpawned = 0;
                waveInProgress = true;
            }
        } else {
            // Спавним врагов
            if (enemiesSpawned < enemiesToSpawn) {
                // ---- BOSS SPAWN ----
                if (wave % 5 == 0 && enemiesSpawned == 0) {
                    enemies.add(factory.createBossEnemy((int) width, (int) height, wave));
                    enemiesSpawned++;  // считаем как 1 врага
                    lastSpawnTime = System.currentTimeMillis();
                    return;
                }

                // ---- NORMAL ZOMBIES ----
                if (System.currentTimeMillis() - lastSpawnTime > 800) {
                    enemies.add(factory.createEnemy((int) width, (int) height, wave));
                    enemiesSpawned++;
                    lastSpawnTime = System.currentTimeMillis();
                }
            } else {
                // Все враги созданы, ждём пока игрок их убьёт
                if (enemies.isEmpty()) {
                    waveInProgress = false;
                    waveStartTime = System.currentTimeMillis();
                }
            }
        }


        // ---------- UPDATE ENEMIES ----------
        for (Enemy e : enemies) {
            e.update(player.getX(), player.getY());
        }


        // ---------- UPDATE BULLETS ----------
        for (Bullet b : bullets) {
            b.update();
        }

        bullets.removeIf(b ->
                b.getSize() <= 0 ||
                        (!b.isFlame && b.isOutOfBounds(width, height)) ||
                        (b.isFlame && b.shouldDisappear())
        );


        // ============================================================
        //                    COLLISIONS (BULLET → ENEMY)
        // ============================================================
        List<Bullet> used = new ArrayList<>();
        List<Enemy> dead = new ArrayList<>();

        for (Bullet b : bullets) {
            for (Enemy e : enemies) {

                if (Math.abs(b.getX() - e.getX()) < e.getSize() &&
                        Math.abs(b.getY() - e.getY()) < e.getSize()) {

                    e.takeDamage(b.getDamage());
                    used.add(b);

                    if (b instanceof FireBullet) e.applyBurn();
                    if (b instanceof PoisonBullet) e.applyPoison();
                }
            }
        }

        bullets.removeAll(used);


        // ============================================================
        //                      REMOVE DEAD ENEMIES
        // ============================================================
        for (Enemy e : enemies)
            if (e.isDead()) dead.add(e);

        for (Enemy e : dead) {
            enemies.remove(e);
            eventManager.notify(GameEvent.ENEMY_KILLED);
        }


        // ============================================================
        //                      PLAYER DAMAGE
        // ============================================================
        for (Enemy e : enemies) {
            if (Math.abs(e.getX() - player.getX()) < player.getSize() &&
                    Math.abs(e.getY() - player.getY()) < player.getSize()) {
                player.takeDamage(1);
            }
        }

        hud.setPlayerHp(player.getHp(), player.getMaxHp());

        if (player.isDead()) gameOver = true;
    }


    // ============================================================
    //                            RENDER
    // ============================================================
    public void render(GraphicsContext gc) {

        // ==== PLAYER ====
        gc.setFill(Color.RED);
        gc.fillRect(player.getX(), player.getY(), player.getSize(), player.getSize());
        drawPlayerHead(gc);

        // HP over player
        double pHp = (double) player.getHp() / player.getMaxHp();
        gc.setFill(Color.RED);
        gc.fillRect(player.getX(), player.getY() - 8, player.getSize(), 4);
        gc.setFill(Color.LIMEGREEN);
        gc.fillRect(player.getX(), player.getY() - 8, player.getSize() * pHp, 4);


        // ==== ENEMIES ====
        for (Enemy e : enemies) {

            gc.setFill(Color.GREEN);
            gc.fillRect(e.getX(), e.getY(), e.getSize(), e.getSize());

            if (e.isBurning()) {
                gc.setFill(Color.ORANGERED);
                for (int i = 0; i < 4; i++)
                    gc.fillOval(e.getX() + randRange(-5, e.getSize() + 5),
                            e.getY() + randRange(-5, e.getSize() + 5),
                            randRange(2, 5),
                            randRange(2, 5));
            }

            if (e.isPoisoned()) {
                gc.setFill(Color.GREENYELLOW);
                for (int i = 0; i < 4; i++)
                    gc.fillOval(e.getX() + randRange(-5, e.getSize() + 5),
                            e.getY() + randRange(-5, e.getSize() + 5),
                            randRange(3, 6),
                            randRange(3, 6));
            }

            double hp = (double) e.getHp() / e.getMaxHp();
            gc.setFill(Color.RED);
            gc.fillRect(e.getX(), e.getY() - 5, e.getSize(), 4);
            gc.setFill(Color.LIMEGREEN);
            gc.fillRect(e.getX(), e.getY() - 5, e.getSize() * hp, 4);
        }


        // ==== BULLETS ====
        for (Bullet b : bullets) {
            gc.setFill(b.getColor());
            gc.fillOval(b.getX(), b.getY(), b.getSize(), b.getSize());
        }

        // HUD
        hud.render(gc);

        gc.setFill(Color.WHITE);
        gc.fillText("WAVE " + wave, 10, 60);
    }


    private double randRange(double min, double max) {
        return min + Math.random() * (max - min);
    }


    private void drawPlayerHead(GraphicsContext gc) {
        double px = player.getX();
        double py = player.getY();
        double size = player.getSize();

        double cx = px + size / 2;
        double cy = py + size / 2;

        double dirX = player.getDirX();
        double dirY = player.getDirY();

        double headLength = size * 0.7;

        double hx = cx + dirX * headLength;
        double hy = cy + dirY * headLength;

        double perpX = -dirY;
        double perpY = dirX;

        double sideOffset = size * 0.3;

        double x1 = cx + perpX * sideOffset;
        double y1 = cy + perpY * sideOffset;

        double x2 = cx - perpX * sideOffset;
        double y2 = cy - perpY * sideOffset;

        gc.setFill(Color.ORANGE);
        gc.fillPolygon(
                new double[]{hx, x1, x2},
                new double[]{hy, y1, y2},
                3
        );
    }

    // ============================================================
    //                         ACTIONS
    // ============================================================
    public void shoot() {
        if (!gameOver) player.shoot(bullets);
    }

    public void setWeapon(int id) {
        switch (id) {
            case 1 -> player.setWeaponStrategy(new PistolStrategy());
            case 2 -> player.setWeaponStrategy(new ShotgunStrategy());
            case 3 -> player.setWeaponStrategy(new FlamethrowerStrategy());
            case 4 -> player.setWeaponStrategy(new FireStrategy());
            case 5 -> player.setWeaponStrategy(new PoisonStrategy());
        }
    }
}
