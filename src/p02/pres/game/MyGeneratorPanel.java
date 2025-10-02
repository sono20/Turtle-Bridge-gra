package p02.pres.game;


import javax.swing.*;
import java.util.ArrayList;

public class MyGeneratorPanel extends JPanel {
    private java.util.List<DigitEventListener> listeners = new ArrayList<>();

    public void addListener(
            DigitEventListener listener) {
        listeners.add(listener);
    }

    public void fireStartEvent() {
        for (DigitEventListener listener : listeners) {
            listener.onStartEvent(new StartEvent(this));
        }
    }

    public void fireResetEvent() {
        for (DigitEventListener listener : listeners) {
            listener.onResetEvent(new ResetEvent(this));
        }
    }

    public void firePlusOneEvent() {
        for (DigitEventListener listener : listeners) {
            listener.onPlusOneEvent(new PlusOneEvent(this));
        }
    }


}

