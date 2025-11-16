package bullet;

import javafx.scene.paint.Color;

public class Bullet {

    protected double x, y;
    protected double dx, dy;

    protected double speed = 8;
    protected double size = 8;

    public double maxDistance = 200;  // дистанция жизни
    private double traveled = 0;
    public boolean isFlame = false;

    protected Color color = Color.YELLOW;
    protected int damage = 10;

    // цвет частицы (0=yellow,1=orange,2=red)
    public int colorType = 0;

    public Bullet(double x, double y, double dx, double dy) {
        this.x = x;
        this.y = y;
        this.dx = dx;
        this.dy = dy;
    }

    public void setSpeed(double s) { this.speed = s; }
    public void setSize(double s) { this.size = s; }

    public double getX() { return x; }
    public double getY() { return y; }
    public double getSize() { return size; }
    public Color getColor() { return color; }
    public int getDamage() { return damage; }

    public void update() {
        x += dx * speed;
        y += dy * speed;

        traveled += speed;
    }

    public boolean shouldDisappear() {
        return traveled >= maxDistance;
    }

    // Для старых проверок
    public boolean isOutOfBounds(double width, double height) {
        return x < 0 || x > width || y < 0 || y > height;
    }
}
