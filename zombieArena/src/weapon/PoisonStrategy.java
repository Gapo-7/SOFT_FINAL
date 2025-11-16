package weapon;

import bullet.*;
import player.Player;
import java.util.List;

public class PoisonStrategy implements ShootingStrategy {

    @Override
    public void shoot(Player player, List<Bullet> bullets) {

        Bullet base = new BasicBullet(
                player.getX(),
                player.getY(),
                player.getDirX(),
                player.getDirY()
        );

        bullets.add(new PoisonBullet(base));
    }
}
