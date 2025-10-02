package p02.pres;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

public class BackgroundPanel extends JPanel {
    private BufferedImage backgroundImage;

    public BackgroundPanel() {
        try (InputStream is = getClass().getResourceAsStream("/resources/Background.png")) {
            if (is != null) {
                backgroundImage = ImageIO.read(is);
            } else {
                System.out.println("Nie znaleziono pliku: /resources/Background.png");
            }
        } catch (IOException e) {
            System.out.println("Błąd podczas ładowania obrazu: " + e.getMessage());
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }
}
