package bullet;

public abstract class BulletDecorator extends Bullet {

    protected Bullet base;

    public BulletDecorator(Bullet base) {
        super(base.x, base.y, base.dx, base.dy);
        this.base = base;
    }

    @Override
    public void update() {
        base.update();
        this.x = base.x;
        this.y = base.y;
    }
}
