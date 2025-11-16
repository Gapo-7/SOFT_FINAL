package weapon;

import bullet.*;
import player.Player;
import java.util.List;

public class FireStrategy implements ShootingStrategy {

    @Override
    public void shoot(Player player, List<Bullet> bullets) {
        Bullet base = new BasicBullet(
                player.getX(),
                player.getY(),
                player.getDirX(),
                player.getDirY()
        );

        bullets.add(new FireBullet(base));
    }
}
