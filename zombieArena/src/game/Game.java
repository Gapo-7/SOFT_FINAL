package game;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class Game extends Application {

    public static final int WIDTH = 1200;
    public static final int HEIGHT = 900;


    @Override
    public void start(Stage stage) {

        GameCanvas gameCanvas = new GameCanvas(WIDTH, HEIGHT);

        StackPane root = new StackPane(gameCanvas);
        Scene scene = new Scene(root, WIDTH, HEIGHT);

        stage.setTitle("Zombie Arena");
        stage.setScene(scene);
        stage.show();

        scene.setOnKeyPressed(e -> gameCanvas.onKeyPressed(e));
        scene.setOnKeyReleased(e -> gameCanvas.onKeyReleased(e));

        // запускаем игровой цикл
    }



}

