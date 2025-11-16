package weapon;

import bullet.Bullet;
import player.Player;

import java.util.List;

public interface ShootingStrategy {
    void shoot(Player player, List<Bullet> bullets);
}
