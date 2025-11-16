package observer;

import java.util.ArrayList;
import java.util.List;

public class EventManager {

    private final List<HUDObserver> observers = new ArrayList<>();

    public void subscribe(HUDObserver obs) {
        observers.add(obs);
    }

    public void notify(GameEvent event) {
        for (HUDObserver obs : observers) {
            obs.onEvent(event);
        }
    }
}
