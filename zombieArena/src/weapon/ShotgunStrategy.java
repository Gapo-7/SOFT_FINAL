package weapon;

import bullet.BasicBullet;
import bullet.Bullet;
import player.Player;

import java.util.List;

public class ShotgunStrategy implements ShootingStrategy {

    @Override
    public void shoot(Player player, List<Bullet> bullets) {

        double px = player.getX() + player.getSize()/2;
        double py = player.getY() + player.getSize()/2;

        double dirX = player.getDirX();
        double dirY = player.getDirY();

        // УГЛЫ разлёта в градусах
        double[] angles = { -20, 0, 20 };

        for (double angleDeg : angles) {
            double angle = Math.toRadians(angleDeg);

            // поворот направления
            double ndx = dirX * Math.cos(angle) - dirY * Math.sin(angle);
            double ndy = dirX * Math.sin(angle) + dirY * Math.cos(angle);

            bullets.add(new BasicBullet(px, py, ndx, ndy));
        }
    }
}
