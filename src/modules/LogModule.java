package modules;

import events.EventListener;

public class LogModule implements EventListener {

    @Override
    public void onEvent(String event) {
        System.out.println("LogModule: запис події -> " + event);
    }
}
