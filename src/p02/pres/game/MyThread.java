package p02.pres.game;

import java.util.ArrayList;

public class MyThread extends Thread implements TickEventListener, DigitEventListener{

    private static MyThread instance;
    private java.util.List<TickEventListener> listeners = new ArrayList<>();
    private volatile boolean isRunning = false;
    private volatile boolean isPaused = true;
    private int interval = 1000;
    private final int initialInterval = 1000;
    private final int minInterval = 100;
    private final int intervalDecrease = 20;
    private final Object pauseLock = new Object();

    private MyThread() {
    }

    public static synchronized MyThread getInstance() {
        if (instance == null) {
            instance = new MyThread();
        }
        return instance;
    }

    public static synchronized void resetInstance(){
        if (instance != null){
            instance.stopThread();
            instance = null;
        }
    }

    public void addTickEventListener(TickEventListener listener) {
        synchronized (listeners) {
            listeners.add(listener);
        }
    }

    private void fireTickEvent() {
        synchronized (listeners) {
            for (TickEventListener listener : listeners) {
                listener.onTickEvent(
                        new TickEvent(this)
                );
            }
        }
    }

    public void pauseAndResetInterval() {
        synchronized (pauseLock) {
            isPaused = true;
            interval = initialInterval;
        }
    }

    public void startOrResumeGame() {
        if (!isRunning) {
            isRunning = true;
            isPaused = false;
            this.start();
        } else if (isPaused) {
            synchronized (pauseLock) {
                isPaused = false;
                pauseLock.notifyAll();
            }
        }
    }

    @Override
    public void run() {
        while (isRunning) {
            synchronized (pauseLock) {
                while (isPaused && isRunning) {
                    try {
                        pauseLock.wait();
                    } catch (InterruptedException e) {
                        isRunning = false;
                        Thread.currentThread().interrupt();
                        break;
                    }
                }
                if (!isRunning)
                    break;
                fireTickEvent();
                if (interval > minInterval) {
                    interval -= intervalDecrease;
                }
            }

            try{
                Thread.sleep(interval);
            } catch (InterruptedException e) {
                isRunning = false;
                Thread.currentThread().interrupt();
            }
        }
    }
    public void stopThread(){
        isRunning = false;
        synchronized (pauseLock){
            pauseLock.notifyAll();
        }
    }
    @Override
    public void onTickEvent(TickEvent evt) {

    }
    @Override
    public void onPlusOneEvent(PlusOneEvent e){
        pauseAndResetInterval();
    }
    @Override
    public void onResetEvent(ResetEvent e){
        pauseAndResetInterval();
    }
    @Override
    public void onStartEvent(StartEvent e){
        startOrResumeGame();
    }
}
