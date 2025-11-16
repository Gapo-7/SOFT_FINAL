package bullet;

import javafx.scene.paint.Color;

public class BasicBullet extends Bullet {

    public BasicBullet(double x, double y, double dx, double dy) {
        super(x, y, dx, dy);
        this.speed = 10;
        this.color = Color.YELLOW;
        this.damage = 10;
    }
}
