package p02.pres.game;

import java.awt.event.*;
import java.util.*;


public class Board implements KeyListener, TickEventListener {

    private final int ROWS = 5;
    private final int COLS = 12;


    private int playerRow = 0;
    private int playerCol = 0;

    private boolean hasPackage = true;

    private int score = 0;
    private final int maxScore = 999;

    private boolean gameOver = false;

    private PlayerState[][] playerStates = new PlayerState[ROWS][COLS];
    private TurtleState[][] turtleStates = new TurtleState[ROWS][COLS];
    private FishState[][] fishStates = new FishState[ROWS][COLS];


    private int[][] turtleTimers = new int[ROWS][COLS];

    private int tickCount = 0;

    private Random rand = new Random();

    public Board() {
        initializeBoard();
        MyThread.getInstance().addTickEventListener(this);
    }

    private void initializeBoard() {
        for (int r = 0; r < ROWS; r++) {
            Arrays.fill(playerStates[r], null);
            Arrays.fill(fishStates[r], null);
            Arrays.fill(turtleStates[r], null);
            Arrays.fill(turtleTimers[r], 0);
        }

        int[] turtleCols = {2, 4, 6, 8, 10};
        for (int r : new int[]{2, 3}) {
            for (int c : turtleCols) {
                turtleStates[r][c] = TurtleState.WATER_RIGHT;
                turtleTimers[r][c] = getRandomTurtleTime();
            }
        }

        playerRow = 0;
        playerCol = 0;
        hasPackage = true;
        playerStates[playerRow][playerCol] = PlayerState.RECEIVING_PACKAGE_LEFT;
    }

    private int getRandomTurtleTime() {
        return 3 + (int)(Math.random()*5);
    }



    private void moveFishesUp() {

        for (int r = 1; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                fishStates[r - 1][c] = fishStates[r][c];
            }
        }

        Arrays.fill(fishStates[ROWS - 1], null);
    }

    private void spawnFish() {
        int chance = (int)(Math.random()*100);
        if (chance < 20) {
            int col = 2 + (int)(Math.random()*9);
            fishStates[ROWS - 1][col] = FishState.FISH;
        }
    }

    private void handleTurtlesDivingLogic() {
        int[] turtleCols = {2, 4, 6, 8, 10};
        for (int r : new int[]{2, 3}) {
            for (int c : turtleCols) {
                if (turtleTimers[r][c] > 0) {
                    turtleTimers[r][c]--;
                }

                if (turtleTimers[r][c] == 0) {
                    TurtleState current = turtleStates[r][c];
                    TurtleState next = null;


                    switch (current) {
                        case TurtleState.WATER_RIGHT:

                            if (r == 3 && fishStates[3][c] == FishState.FISH) {
                                next = TurtleState.DOVE_RIGHT;
                            } else {
                                next = TurtleState.HEAD_UNDER_RIGHT;
                            }
                            break;
                        case TurtleState.HEAD_UNDER_RIGHT:
                            next = TurtleState.DOVE_RIGHT;
                            break;
                        case TurtleState.DOVE_RIGHT:
                            next = TurtleState.WATER_RIGHT;
                            break;
                        default:
                            next = TurtleState.WATER_RIGHT;
                    }
                    turtleStates[r][c] = next;
                    turtleTimers[r][c] = getRandomTurtleTime();
                }
            }
        }
    }

    public void setFishState(int row, int col, FishState fish) {
        this.fishStates[row][col] = fish;
    }
    public void setPlayerStates(int row, int col, PlayerState player){
        this.playerStates[row][col] = player;
    }
    public void setTurtleStates(int row, int col, TurtleState turtle) {
        this.turtleStates[row][col] = turtle;
    }


    private void updatePlayerStateOnPosition() {
        for (int r = 0; r < playerStates.length; r++)
            for (int c = 0; c < playerStates[0].length; c++)
                playerStates[r][c] = null;
        if (playerRow == 0) {
            if (playerCol == 0) {
                playerStates[playerRow][playerCol] = hasPackage ? PlayerState.RECEIVING_PACKAGE_LEFT : PlayerState.RECEIVING_PACKAGE_LEFT;
            } else if (playerCol == COLS - 1) {
                playerStates[playerRow][playerCol] = hasPackage ? PlayerState.PASSING_PACKAGE : PlayerState.PASSING_PACKAGE;
            } else {
                playerStates[playerRow][playerCol] = hasPackage ? PlayerState.JUMPING_WITH_PACKAGE : PlayerState.LANDING_EVEN_WITHOUT_PACKAGE;
            }
            return;
        }

        if (playerRow == 2 || playerRow == 3) {
            TurtleState ts = turtleStates[playerRow][playerCol];
            if (ts == null) {
                handleGameOver();
                return;
            }

            switch (ts) {
                case TurtleState.WATER_RIGHT:
                    playerStates[playerRow][playerCol] = hasPackage ? PlayerState.LANDING_EVEN_WITH_PACKAGE : PlayerState.LANDING_EVEN_WITHOUT_PACKAGE;
                    break;
                case TurtleState.HEAD_UNDER_RIGHT:
                    playerStates[playerRow][playerCol] = hasPackage ? PlayerState.UNDERWATER_WITH_PACKAGE : PlayerState.UNDERWATER_NO_PACKAGE;
                    break;
                case TurtleState.DOVE_RIGHT:
                    handleGameOver();
                    break;
                default:
                    playerStates[playerRow][playerCol] = null;
            }
        } else {
            handleGameOver();
        }
    }

    private void checkScoreAndGameOver() {
        if (playerRow == 0 && playerCol == COLS - 1 && hasPackage) {
            score++;
            hasPackage = false;

        }

        if (playerRow == 0 && playerCol == 0 && !hasPackage) {
            score++;
            hasPackage = true;

        }

        if (score >= maxScore) {
            handleGameOver();
        }
    }

    public void handleGameOver() {
        gameOver = true;
        MyThread.getInstance().pauseAndResetInterval();
    }

    public boolean updatePlayerPosition(int newRow, int newCol) {
        if (gameOver|| newRow < 0 || newRow >= ROWS || newCol < 0 || newCol >= COLS) return false;
        playerStates[playerRow][playerCol] = null;
        playerRow = newRow;
        playerCol = newCol;

        updatePlayerStateOnPosition();

        return true;
    }

    @Override
    public void keyPressed(KeyEvent e) {

    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (gameOver) return;
        char keyChar = e.getKeyChar();
        if (keyChar == 'a') {
            updatePlayerPosition(playerRow, playerCol - 1);
        } else if (keyChar == 'd') {
            updatePlayerPosition(playerRow, playerCol + 1);
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void onTickEvent(TickEvent e) {
        if (gameOver) return;

        tickCount++;

        moveFishesUp();

        handleTurtlesDivingLogic();

        spawnFish();


        updatePlayerStateOnPosition();

        checkScoreAndGameOver();
    }
    public PlayerState getPlayerState(int row, int col) {
        return playerStates[row][col];
    }
    public TurtleState getTurtleState(int row, int col) {
        if (row == 2 && turtleStates[row][col] != null) {
            return turtleStates[row][col];
        }
        return null;
    }
    public FishState getFishState(int row, int col) {
        return fishStates[row][col];
    }
    public int getPlayerRow(){
        return playerRow;
    }
    public int getPlayerCol(){
        return playerCol;
    }
    public boolean isGameOver(){
        return gameOver;
    }
    public int getScore(){
        return score;
    }
}
