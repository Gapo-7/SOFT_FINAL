package player;
import weapon.*;

public class PlayerDirector {

    public static Player createDefaultPlayer() {
        return new PlayerBuilder()
                .setX(400)
                .setY(300)
                .setSpeed(3.0)
                .setSize(40)
                .setWeapon(new PistolStrategy())    // или другое
                .build();

    }
}
