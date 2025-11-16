package weapon;

import bullet.BasicBullet;
import bullet.Bullet;
import player.Player;

import java.util.List;

public class PistolStrategy implements ShootingStrategy {

    @Override
    public void shoot(Player player, List<Bullet> bullets) {

        bullets.add(new BasicBullet(
                player.getX() + player.getSize()/2,
                player.getY() + player.getSize()/2,
                player.getDirX(),
                player.getDirY()
        ));
    }

}
