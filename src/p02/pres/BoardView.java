package p02.pres;

import p02.pres.game.*;

import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import p02.pres.game.Board;

import javax.swing.*;
import java.awt.*;

public class BoardView extends JFrame implements KeyListener, TickEventListener {
    private final BackgroundPanel backgroundPanel;
    private final JTable gameTable;
    private final GameBoardModel gameBoardModel;
    private final Board gameBoard;
    private final Counter scoreCounter;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(BoardView::new);
    }

    public BoardView() {
        super("Turtle Bridge");


        gameBoard = new Board();
        gameBoardModel = new GameBoardModel(gameBoard);

        gameTable = new JTable(gameBoardModel) {
            @Override
            public Class<?> getColumnClass(int column) {
                return ImageIcon.class;
            }
        };
        DefaultTableModel dtm = new DefaultTableModel(){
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
                TurtleState turtle = gameBoard.getTurtleState(row, col);
                if (turtle != null) {
                    return turtle.getIcon();
                }
                PlayerState playerState = gameBoard.getPlayerState(row, col);
                if (playerState != null){
                    return playerState.getIcon();
                }
                FishState fish = gameBoard.getFishState(row,col);
                if (fish != null){
                    return fish;
                }
                return null;
            }

            @Override
            public Class<?> getColumnClass(int columnIndex) {
                return Enum.class;
            }

            @Override
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return false;
            }
            @Override
            public void setValueAt(Object value, int row, int col){
                if (value instanceof PlayerState){
                    gameBoard.setPlayerStates(row, col, (PlayerState) value);
                    fireTableCellUpdated(row,col);
                }
                if (value instanceof FishState){
                    gameBoard.setFishState(row, col, (FishState) value);
                    fireTableCellUpdated(row, col);
                }
                if (value instanceof TurtleState){
                    gameBoard.setTurtleStates(row, col, (TurtleState) value);
                    fireTableCellUpdated(row,col);
                }
            }

        };
        gameTable.setModel(dtm);
        gameTable.setRowHeight(50);
        gameTable.addKeyListener(gameBoard);
        gameTable.setFocusable(true);
        gameTable.requestFocusInWindow();


        gameTable.setDefaultEditor(FishState.class, new FishStateCellEditor());
        gameTable.setDefaultEditor(PlayerState.class, new PlayerStateCellEditor());
        gameTable.setDefaultEditor(TurtleState.class, new TurtleStateCellEditor());
        gameTable.setBounds(100,100,740,500);
        gameTable.setOpaque(false);
        ((DefaultTableCellRenderer)gameTable.getDefaultRenderer(Object.class)).setOpaque(false);
        gameTable.setShowGrid(false);
        gameTable.setIntercellSpacing(new Dimension(0, 0));
        gameTable.setBackground(new Color(0, 0, 0, 0));
        gameTable.setForeground(Color.WHITE);

        ImageCellRenderer renderer = new ImageCellRenderer();
        renderer.setOpaque(false);
        gameTable.setDefaultRenderer(FishState.class, renderer);
        gameTable.setDefaultRenderer(PlayerState.class, renderer);
        gameTable.setDefaultRenderer(TurtleState.class, renderer);

        scoreCounter = new Counter();
        scoreCounter.setOpaque(false);

        backgroundPanel = new BackgroundPanel();
        backgroundPanel.setLayout(null);

        backgroundPanel.add(gameTable);
        backgroundPanel.add(scoreCounter);

        this.setContentPane(backgroundPanel);
        this.setSize(1000, 500);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.addKeyListener(this);
        this.setFocusable(true);
        this.requestFocusInWindow();



        MyThread.getInstance().addTickEventListener(this);

        setVisible(true);
        SwingUtilities.invokeLater(() -> gameTable.requestFocusInWindow());
    }


    @Override
    public void keyPressed(KeyEvent e) {
        gameBoard.keyPressed(e);
        refreshBoardView();
    }

    @Override
    public void keyReleased(KeyEvent e) {
        gameBoard.keyReleased(e);
        refreshBoardView();
    }

    @Override
    public void keyTyped(KeyEvent e) {
        gameBoard.keyTyped(e);
    }

    @Override
    public void onTickEvent(TickEvent e) {
        refreshBoardView();
    }

    private void refreshBoardView() {
        SwingUtilities.invokeLater(() -> {
            scoreCounter.setValue(gameBoard.getScore());
        });
    }
}
