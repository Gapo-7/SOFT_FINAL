package game;

import javafx.animation.AnimationTimer;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyEvent;

public class GameCanvas extends Canvas {

    private GraphicsContext gc;
    private AnimationTimer timer;

    // управление
    private boolean up, down, left, right;

    private GameController controller;

    public GameCanvas(double width, double height) {
        super(width, height);

        gc = getGraphicsContext2D();
        controller = new GameController();

        startLoop();
    }

    private void startLoop() {
        timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                controller.update(up, down, left, right, getWidth(), getHeight());
                render();
            }
        };
        timer.start();
    }

    private void render() {
        gc.clearRect(0, 0, getWidth(), getHeight());

        // фон
        gc.setFill(javafx.scene.paint.Color.BLACK);
        gc.fillRect(0, 0, getWidth(), getHeight());

        controller.render(gc);

        if (controller.isGameOver()) {
            gc.setFill(new javafx.scene.paint.Color(0, 0, 0, 0.5));
            gc.fillRect(0, 0, getWidth(), getHeight());

            gc.setFill(javafx.scene.paint.Color.WHITE);
            gc.fillText("GAME OVER", getWidth() / 2 - 60, getHeight() / 2);
            gc.fillText("Press R to restart", getWidth() / 2 - 70, getHeight() / 2 + 20);
        }
    }

    // ===========================
    //       Управление
    // ===========================
    public void onKeyPressed(KeyEvent e) {

        if (controller.isGameOver()) {
            if (e.getCode() == javafx.scene.input.KeyCode.R) {
                controller.restartGame();
            }
            return;
        }

        switch (e.getCode()) {
            case W -> up = true;
            case S -> down = true;
            case A -> left = true;
            case D -> right = true;

            case SPACE -> controller.shoot();

            case DIGIT1 -> controller.setWeapon(1);
            case DIGIT2 -> controller.setWeapon(2);
            case DIGIT3 -> controller.setWeapon(3);
            case DIGIT4 -> controller.setWeapon(4);
            case DIGIT5 -> controller.setWeapon(5);
        }
    }

    public void onKeyReleased(KeyEvent e) {
        if (controller.isGameOver()) return;

        switch (e.getCode()) {
            case W -> up = false;
            case S -> down = false;
            case A -> left = false;
            case D -> right = false;
        }
    }
}
