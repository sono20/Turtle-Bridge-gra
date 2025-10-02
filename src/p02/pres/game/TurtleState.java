package p02.pres.game;

import javax.swing.*;
import java.net.URL;

public enum TurtleState {
    DEFAULT("zolw3 (1).png"),
    WATER_RIGHT("zolw_na_wodzie_patrzacy_do_prawej (1).png"),
    HEAD_UNDER_RIGHT("zolw_z_glowa_pod_Woda_do_prawej (1).png"),
    DOVE_RIGHT("zolw_zanurkowal_do_Prawej (1).png");

    private final String filename;
    private final ImageIcon icon;

    TurtleState(String filename) {
        this.filename = filename;
        URL url = getClass().getResource("/" + filename);
        if (url != null) {
            this.icon = new ImageIcon(url);
        } else {
            this.icon = null;
        }
    }

    public ImageIcon getIcon() {
        return icon;
    }

    public String getFilename() {
        return filename;
    }
}