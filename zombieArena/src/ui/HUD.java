package ui;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import observer.GameEvent;
import observer.HUDObserver;

public class HUD implements HUDObserver {
    private int playerHp = 100;
    private int playerMaxHp = 100;
    private int kills = 0;

    @Override
    public void onEvent(GameEvent event) {
        if (event == GameEvent.ENEMY_KILLED) {
            kills++;
        }
    }

    public void setPlayerHp(int hp, int maxHp) {
        this.playerHp = hp;
        this.playerMaxHp = maxHp;
    }

    public void setKills(int value) {   // ← ВОТ ЭТО НУЖНО ДОБАВИТЬ
        this.kills = value;
    }

    public void render(GraphicsContext gc) {
        gc.setFill(Color.WHITE);
        gc.fillText("HP: " + playerHp + " / " + playerMaxHp, 10, 20);
        gc.fillText("Kills: " + kills, 10, 40);
    }
}
