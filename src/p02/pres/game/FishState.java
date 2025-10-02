package p02.pres.game;

import javax.swing.*;
import java.net.URL;

public enum FishState {
    FISH("rybka_patrzaca_w_lewo (1).png");

    private final String filename;
    private final ImageIcon icon;

    FishState(String filename) {
        this.filename = filename;
        URL url = getClass().getResource("/" + filename);
        if (url != null) {
            this.icon = new ImageIcon(url);
        } else {
            System.err.println("Nie znaleziono pliku graficznego: " + filename);
            this.icon = null;
        }
    }

    public String getFilename() {
        return filename;
    }

    public ImageIcon getIcon() {
        return icon;
    }
}