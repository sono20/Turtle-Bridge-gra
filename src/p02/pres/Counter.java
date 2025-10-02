package p02.pres;
import p02.pres.game.PlusOneEvent;
import p02.pres.game.SevenSegmentDigit;
import javax.swing.*;
import java.awt.*;

public class Counter extends JPanel {
    private final SevenSegmentDigit hundreds;
    private final SevenSegmentDigit tens;
    private final SevenSegmentDigit units;

    public Counter(){
        setLayout(new FlowLayout(FlowLayout.LEFT,10,10));

        hundreds = new SevenSegmentDigit();
        tens = new SevenSegmentDigit();
        units = new SevenSegmentDigit();

        units.setNextDigitListener(tens);
        tens.setNextDigitListener(hundreds);

        add(hundreds);
        add(tens);
        add(units);
    }

    public void plusOne(){
        units.onPlusOneEvent(new PlusOneEvent(this));
    }
    public void setValue(int value){
        hundreds.setCurrentDigitState((value/100)%10);
        tens.setCurrentDigitState((value/10)%10);
        units.setCurrentDigitState(value%10);
    }
    public void reset(){
        setValue(0);
    }

}
