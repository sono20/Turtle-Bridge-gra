package p02.pres;

import p02.pres.game.Board;
import p02.pres.game.FishState;
import p02.pres.game.PlayerState;
import p02.pres.game.TurtleState;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class ImageCellRenderer extends DefaultTableCellRenderer {
    private final Map<Enum<?>, ImageIcon> icons = new HashMap<>();

    public ImageCellRenderer(){
        for (PlayerState state : PlayerState.values()) {
            icons.put(state, loadIcon("resources/" + state.getFilename()));
        }
        for (TurtleState state : TurtleState.values()) {
            icons.put(state, loadIcon("resources/" + state.getFilename()));
        }
        for (FishState state : FishState.values()) {
            icons.put(state, loadIcon("resources/" + state.getFilename()));
        }
        setOpaque(false);
    }

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value,
                                                   boolean isSelected, boolean hasFocus,
                                                   int row, int column) {
        JLabel label = (JLabel) super.getTableCellRendererComponent(
                table, value, isSelected, hasFocus, row, column);

        label.setIcon(icons.getOrDefault(value, null));
        label.setText("");
        label.setOpaque(false);
        label.setBackground(new Color(0,0,0,0));
        label.setBorder(null);

        if (icons.containsKey(value)){
            label.setIcon(icons.get(value));
        } else {
            label.setIcon(null);
            label.setText("");
        }
        return label;
    }
    private ImageIcon loadIcon(String path){
        URL url = getClass().getClassLoader().getResource(path);
        return url != null ? new ImageIcon(url) : null;
    }
}
