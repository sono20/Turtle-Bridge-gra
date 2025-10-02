package p02.pres;

import p02.pres.game.TurtleState;

import javax.swing.*;
import javax.swing.table.TableCellEditor;
import java.awt.*;
import java.net.URL;

public class TurtleStateCellEditor extends AbstractCellEditor implements TableCellEditor {
    private final JComboBox<TurtleState> comboBox;

    public TurtleStateCellEditor() {
        comboBox = new JComboBox<>(TurtleState.values());
        comboBox.setRenderer(new TurtleStateComboBoxRenderer());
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

    private static class TurtleStateComboBoxRenderer extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
            JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            if (value instanceof TurtleState) {
                TurtleState state = (TurtleState) value;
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

