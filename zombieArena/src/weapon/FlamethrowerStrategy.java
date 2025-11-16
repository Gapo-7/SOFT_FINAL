package weapon;

import bullet.BasicBullet;
import bullet.Bullet;
import player.Player;

import java.util.List;

public class FlamethrowerStrategy implements ShootingStrategy {

    @Override
    public void shoot(Player player, List<Bullet> bullets) {

        double px = player.getX() + player.getSize()/2;
        double py = player.getY() + player.getSize()/2;

        double dirX = player.getDirX();
        double dirY = player.getDirY();




        // количество частиц
        int particles = 10 + (int)(Math.random() * 8); // 10–18

        for (int i = 0; i < particles; i++) {

            // широкий угол — FLAME EFFECT
            double angle = Math.toRadians((Math.random() - 0.5) * 70); // ±35°

            // ПОВОРОТ ВЕКТОРА
            double ndx = dirX * Math.cos(angle) - dirY * Math.sin(angle);
            double ndy = dirX * Math.sin(angle) + dirY * Math.cos(angle);

            BasicBullet b = new BasicBullet(px, py, ndx, ndy);
            b.isFlame = true;


            // маленькая скорость
            b.setSpeed(1.5 + Math.random() * 1.0);  // 1.5–2.5 px/frame

            // маленький размер (частицы)
            b.setSize(4 + Math.random() * 2);  // 4–6

            // ультра короткая дистанция (как реальный огонь)
            b.maxDistance = 60 + Math.random() * 60;   // 60–120 px

            // цветовая подсказка (см. ниже)
            b.colorType = (int)(Math.random() * 3);  // 0=yellow,1=orange,2=red

            bullets.add(b);
        }
    }
}
