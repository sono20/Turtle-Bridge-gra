package p02.pres;

import p02.pres.game.Board;
import p02.pres.game.PlayerState;
import p02.pres.game.TurtleState;
import p02.pres.game.FishState;
import javax.swing.table.AbstractTableModel;

public class GameBoardModel extends AbstractTableModel {
    private final Board board;

    public GameBoardModel(Board board) {
        this.board = board;
    }

    @Override
    public int getRowCount() {
        return 5;
    }

    @Override
    public int getColumnCount() {
        return 12;
    }

    @Override
    public Object getValueAt(int row, int col) {
        PlayerState player = board.getPlayerState(row, col);
        if (player != null){
            return player;
        }
        TurtleState turtle = board.getTurtleState(row, col);
        if (turtle != null) {
            return turtle;
        }
        FishState fish = board.getFishState(row,col);
        if (fish != null){
            return fish;
        }
        return null;
    }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
        for (int row = 0; row < getRowCount(); row++) {
            Object value = getValueAt(row, columnIndex);
            if (value != null) {
                return value.getClass();
            }
        }
        return Object.class;
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false;
    }
    @Override
    public void setValueAt(Object value, int row, int col){
        if (value instanceof PlayerState){
            board.setPlayerStates(row, col, (PlayerState) value);
            fireTableCellUpdated(row,col);
        }
        if (value instanceof FishState){
            board.setFishState(row, col, (FishState) value);
            fireTableCellUpdated(row, col);
        }
        if (value instanceof TurtleState){
            board.setTurtleStates(row, col, (TurtleState) value);
            fireTableCellUpdated(row,col);
        }
    }

}
