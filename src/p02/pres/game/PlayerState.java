package p02.pres.game;

import javax.swing.*;
import java.net.URL;

public enum PlayerState {
    UNDERWATER_NO_PACKAGE("ludzik_pod_woda_bez_paczki (1).png"),
    UNDERWATER_WITH_PACKAGE("ludzik_pod_woda_z_paczka (1).png"),
    PASSING_PACKAGE("przekazanie_paczki (1).png"),
    RECEIVING_PACKAGE_LEFT("odebranie_paczki.png"),
    JUMPING_WITH_PACKAGE("w_powietrzu_z_paczka (1).png"),
    LANDING_ODD_WITH_PACKAGE("skok_na_nieparzystego_z_paczka (1).png"),
    LANDING_EVEN_WITH_PACKAGE("skok_na_parzystego_z_paczka (2).png"),
    LANDING_EVEN_WITHOUT_PACKAGE("wyladowanie_na_parzystego_bez_paczki (1).png");
    private final String filename;
    private final ImageIcon icon;

    PlayerState(String filename) {
        this.filename = filename;
        URL url = getClass().getResource("/" + filename);
        if (url != null) {
            this.icon = new ImageIcon(url);
        } else {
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