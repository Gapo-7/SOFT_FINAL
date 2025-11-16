package bullet;

import javafx.scene.paint.Color;

public class FireBullet extends BulletDecorator {

    private int life = 20;  // исчезает быстрее
    private double flameGrow = 0.5; // огонь расширяется

    public FireBullet(Bullet base) {
        super(base);
        this.color = Color.ORANGE;
        this.damage = base.getDamage() + 5;
    }

    @Override
    public void update() {
        super.update();
        size += flameGrow;
        life--;

        // исчезает после "жжения"
        if (life <= 0) size = 0;
    }
}
