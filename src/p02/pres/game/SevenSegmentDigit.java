package p02.pres.game;

import javax.swing.*;
import java.awt.*;

public class SevenSegmentDigit extends JPanel implements DigitEventListener {
    private int currentDigitState = 0;
    private DigitEventListener nextDigitListener;

    public void setNextDigitListener(DigitEventListener listener){
        this.nextDigitListener = listener;
    }

    public void setCurrentDigitState(int value){
        this.currentDigitState = value%10;
        repaint();
    }

    public int getCurrentDigitState(){
        return currentDigitState;
    }
    @Override
    public void onStartEvent(StartEvent e) {
        this.currentDigitState = 0;
        repaint();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.BLACK);
        g.fillRect(0,0,getWidth(),getHeight());
        if (currentDigitState>=0){
            drawDigit(g,currentDigitState,50,50);
        }
    }


    @Override
    public void onPlusOneEvent(PlusOneEvent e) {
        this.currentDigitState++;
        if (this.currentDigitState > 9) {
            this.currentDigitState = 0;
            if (nextDigitListener != null){
                nextDigitListener.onPlusOneEvent(new PlusOneEvent(this));
            }
        }
        repaint();
    }

    @Override
    public void onResetEvent(ResetEvent e) {
        this.currentDigitState = 0;
        repaint();
    }

    private void drawDigit(Graphics g, int digit, int x, int y) {
        int w = 8;
        int l = 30;


        boolean[][] segments = {
                {true, true, true, true, true, true, false},
                {true, true, false, true, true, false, true},
                {true, true, true, true, false, false, true},
                {false, true, true, false, false, true, true},
                {true, false, true, true, false, true, true},
                {true, false, true, true, true, true, true},
                {true, true, true, false, false, false, false},
                {true, true, true, true, true, true, true},
                {true, true, true, true, false, true, true}
        };

        boolean[] s = segments[digit];
        g.setColor(Color.RED);

        if (s[0]) g.fillRect(x + w, y, l, w);

        if (s[1]) g.fillRect(x + l + w, y + w, w, l);

        if (s[2]) g.fillRect(x + l + w, y + l + w, w, l);

        if (s[3]) g.fillRect(x + w, y + 2 * l + w, l, w);

        if (s[4]) g.fillRect(x, y + l + w, w, l);

        if (s[5]) g.fillRect(x, y + w, w, l);

        if (s[6]) g.fillRect(x + w, y + l, l, w);
    }
}
