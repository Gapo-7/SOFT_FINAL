package player;

import weapon.ShootingStrategy;
import weapon.*;

public class PlayerBuilder {
    private double x = 400;   // дефолт — центр карты
    private double y = 300;
    private double speed = 1.5;
    private double size = 40;


    private ShootingStrategy weaponStrategy = new PistolStrategy(); // можно default


    public PlayerBuilder setX(double x) {
        this.x = x;
        return this;
    }

    public PlayerBuilder setY(double y) {
        this.y = y;
        return this;
    }

    public PlayerBuilder setSpeed(double speed) {
        this.speed = speed;
        return this;
    }

    public PlayerBuilder setSize(double size) {
        this.size = size;
        return this;
    }
    public PlayerBuilder setWeapon(ShootingStrategy weapon) {
        this.weaponStrategy = weapon;
        return this;
    }


    public Player build() {
        return new Player(x, y, speed, size, weaponStrategy);
    }
}
