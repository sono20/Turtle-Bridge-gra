package p02.pres;

import p02.pres.game.PlayerState;

import javax.swing.*;
import javax.swing.table.TableCellEditor;
import java.awt.*;
import java.net.URL;

public class PlayerStateCellEditor extends AbstractCellEditor implements TableCellEditor {
    private final JComboBox<PlayerState> comboBox;

    public PlayerStateCellEditor() {
        comboBox = new JComboBox<>(PlayerState.values());
        comboBox.setRenderer(new PlayerStateComboBoxRenderer());
    }

    @Override
    public Object getCellEditorValue() {
        return comboBox.getSelectedItem();
    }

    @Override
    public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
        comboBox.setSelectedItem(value);
        return comboBox;
    }

    private static class PlayerStateComboBoxRenderer extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
            JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            if (value instanceof PlayerState) {
                PlayerState state = (PlayerState) value;
                label.setIcon(loadIcon("resources/" + state.getFilename()));
                label.setText(state.name());
            } else {
                label.setIcon(null);
            }
            return label;
        }

        private ImageIcon loadIcon(String path) {
            URL url = getClass().getClassLoader().getResource(path);
            return url != null ? new ImageIcon(url) : null;
        }
    }
}
