package bullet;

import javafx.scene.paint.Color;

public class PoisonBullet extends BulletDecorator {

    private int smoke = 40;

    public PoisonBullet(Bullet base) {
        super(base);
        this.color = Color.GREENYELLOW;
        this.damage = base.getDamage() + 2;
    }

    @Override
    public void update() {
        super.update();
        size *= 0.97; // дым рассеивается
        smoke--;

        if (smoke <= 0) size = 0;
    }
}
