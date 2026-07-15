package pt.ipbeja.estig.po2.snowman.model;

import javafx.stage.FileChooser;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class BoardModel {

    private List<List<PositionContent>> board;

    private Monster monster;
    private List<SnowBall> snowBalls;
    private int moveCount = 0;
    private List<List<PositionContent>> startedBoard;

    private Monster startedMonster;
    private List<SnowBall> startedSnowBalls;

    private List<GameState> history;
    private int stateIndex = -1;

    public BoardModel(List<List<PositionContent>> board, Monster monster, List<SnowBall> snowBalls) {
        this.board = board;
        this.monster = monster;
        this.snowBalls = snowBalls;

        this.startedBoard = new ArrayList<>();
        for (List<PositionContent> row : board) {
            this.startedBoard.add(new ArrayList<>(row));
        }
        this.startedMonster = new Monster(monster.getRow(), monster.getCol());

        this.startedSnowBalls = new ArrayList<>();
        for (SnowBall snowBall : snowBalls) {
            this.startedSnowBalls.add(new SnowBall(snowBall.getRow(), snowBall.getCol(), snowBall.getSnowBallType()));
        }

        this.history = new ArrayList<>();
    }

    public PositionContent getPositionContent(int row, int col) {
        return this.board.get(row).get(col);
    }

    public List<List<PositionContent>> getBoard() {
        return board;
    }

    public List<SnowBall> getSnowBalls() {
        return snowBalls;
    }

    public Monster getMonster() {
        return monster;
    }

    public List<List<PositionContent>> getStartedBoard() {
        return startedBoard;
    }

    /**
     * Move the monster in one direction
     * @param direction direction for move the monster
     */
    public void moveMonster(Direction direction) {
        int actualRow = monster.getRow();
        int actualCol = monster.getCol();

        int newRow = actualRow;
        int newCol = actualCol;

        //According to the direction calculate the new position of the monster
        switch (direction) {
            case front -> newRow++;
            case behind -> newRow--;
            case left -> newCol--;
            case right -> newCol++;
        }

        if (!isInsideTheBoard(newRow, newCol)) return; //Verify if that position is inside the board

        SnowBall ball = getSnowBall(newRow, newCol);

        if (ball != null) {
            handleSnowBall(newRow, newCol, direction, ball);
        } else {
            if (hasObstacles(newRow, newCol) || getSnowBall(newRow, newCol) != null) return;
            moveTo(direction);
        }
    }

    /**
     * Case the snowball exist this function decomposite, stack or make her grow
     * @param row snowball row
     * @param col snowball col
     * @param direction direction when the monster is trying to move
     * @param ball the snowball for try to move
     */
    private void handleSnowBall(int row, int col, Direction direction, SnowBall ball) {
        int ballNewRow = row;
        int ballNewCol = col;

        //According to the direction calculate the new position of the snowball
        switch (direction) {
            case front -> ballNewRow++;
            case behind -> ballNewRow--;
            case left -> ballNewCol--;
            case right -> ballNewCol++;
        }

        if (!isInsideTheBoard(ballNewRow, ballNewCol) || hasObstacles(ballNewRow, ballNewCol)) return; //Verify if that position is inside the board

        //Verify if the snowball is for composite
        if (ball.isComposite()) {
            if (getSnowBall(ballNewRow, ballNewCol) == null && !hasObstacles(ballNewRow, ballNewCol)) {
                decompose(ball, row, col, ballNewRow, ballNewCol);
            }
        }

        SnowBall stackable = getSnowBall(ballNewRow, ballNewCol);

        //Verify if the snowball is for stack
        if (stackable != null && canStack(ball, stackable)) {
            stack(ball, stackable);
            moveTo(direction);
            return;
        }

        //Verify if the snowball is for grow
        if (stackable == null) {
            if (canGrow(ball)) {
                ball.grow();
                board.get(row).set(col, PositionContent.NO_SNOW);
                ball.setPosition(ballNewRow, ballNewCol);
                moveTo(direction);
            } else if (getSnowBall(ballNewRow, ballNewCol) == null) {
                ball.setPosition(ballNewRow, ballNewCol);
                moveTo(direction);
            }
        }

    }

    /**
     * Verify if the snowball is able to grow
     * @param ball
     * @return
     */
    private boolean canGrow(SnowBall ball) {
        return board.get(ball.getRow()).get(ball.getCol()) == PositionContent.SNOW &&
                ball.getSnowBallType() != SnowBallType.BIG;
    }

    /**
     * Move the monster and reload her position
     * @param direction direction for move the monster
     */
    private void moveTo(Direction direction) {
        monster.moveTo(direction);
        moveCount++;
    }

    /**
     * Verify if the snowball is for stack
     * @param ball ball moved by monster
     * @param target ball for put the other ball inside
     * @return return if the balls as able to stack
     */
    private boolean canStack(SnowBall ball, SnowBall target) {
        if(ball.getSnowBallType() == target.getSnowBallType()) return false;
        if (ball.getSnowBallType() == SnowBallType.SMALL && target.getSnowBallType() == SnowBallType.AVERAGE) return true;
        if (ball.getSnowBallType() == SnowBallType.AVERAGE && target.getSnowBallType() == SnowBallType.BIG) return true;
        if(ball.getSnowBallType() == SnowBallType.SMALL && target.getSnowBallType() == SnowBallType.BIG_AVERAGE) return true;
        if(ball.getSnowBallType() == SnowBallType.SMALL && target.getSnowBallType() == SnowBallType.BIG) return true;

        return false;
    }

    /**
     * Decompose the ball
     * @param composeBall the compose ball for decompose
     * @param row1 row of first ball result of the decomposed
     * @param col1 col of first ball result of the decomposed
     * @param row2 row of second ball result of the decomposed
     * @param col2 col of second ball result of the decomposed
     */
    private void decompose(SnowBall composeBall, int row1, int col1, int row2, int col2) {
        snowBalls.remove(composeBall);

        switch (composeBall.getSnowBallType()) {
            case BIG_AVERAGE -> {
                snowBalls.add(new SnowBall(row1, col1, SnowBallType.BIG));
                snowBalls.add(new SnowBall(row2, col2, SnowBallType.AVERAGE));
            }
            case AVERAGE_SMALL -> {
                snowBalls.add(new SnowBall(row1, col1, SnowBallType.AVERAGE));
                snowBalls.add(new SnowBall(row2, col2, SnowBallType.SMALL));
            }
            case BIG_SMALL -> {
                snowBalls.add(new SnowBall(row1, col1, SnowBallType.BIG));
                snowBalls.add(new SnowBall(row2, col2, SnowBallType.SMALL));
            }
        }
    }

    /**
     * Stack the balls
     * @param ball this ball is for stack on top of another one
     * @param target this ball is the other go up
     */
    private void stack(SnowBall ball, SnowBall target) {
        snowBalls.remove(ball);
        snowBalls.remove(target);

        switch (ball.getSnowBallType()) {
            case SMALL -> {
                switch (target.getSnowBallType()) {
                    case BIG_AVERAGE -> {

                        SnowBall snowMan = new SnowBall(target.getRow(), target.getCol(), SnowBallType.SNOWMAN);
                        snowBalls.add(snowMan);
                        board.get(snowMan.getRow()).set(snowMan.getCol(), PositionContent.SNOWMAN);
                    }
                    case AVERAGE -> {
                        SnowBall snowBall = new SnowBall(target.getRow(), target.getCol(), SnowBallType.AVERAGE_SMALL);
                        snowBalls.add(snowBall);
                    }
                    case BIG -> {
                        SnowBall snowBall  = new SnowBall(target.getRow(), target.getCol(), SnowBallType.BIG_SMALL);
                        snowBalls.add(snowBall);
                    }
                }
            }
            case AVERAGE -> {

                switch (target.getSnowBallType()) {
                    case BIG -> {
                        SnowBall snowBall = new SnowBall(target.getRow(), target.getCol(), SnowBallType.BIG_AVERAGE);
                        snowBalls.add(snowBall);
                    }
                }
            }
        }
    }

    /**
     * Verify if it has obstacles before the monster or the snowball
     * @param row row before the monster or snowball
     * @param col col before the monster or snowball
     * @return if it has or not an obstacle
     */
    private boolean hasObstacles(int row, int col) {
        PositionContent position = board.get(row).get(col);
        return position == PositionContent.BLOCK || position == PositionContent.SNOWMAN;
    }

    /**
     * Get a snowball in one position
     * @param row row for verifying
     * @param col col for verifying
     * @return the snowball
     */
    public SnowBall getSnowBall(int row, int col) {
        for(SnowBall snowBall : snowBalls) {
            if(snowBall.getRow() == row && snowBall.getCol() == col) {
                return snowBall;
            }
        }
        return null;
    }

    /**
     * Verify if a determinate position is inside the board
     * @param row row for verifying
     * @param col col for verifying
     * @return id has or not inside the board
     */
    private boolean isInsideTheBoard(int row, int col) {
        return row >= 0 && row < board.size() &&
                col >= 0 && col < board.get(0).size();
    }

    /**
     * Verify if it has or not a snowman
     * @return
     */
    public boolean isGameOver() {
        for(SnowBall snowBall : snowBalls) {
            if(snowBall.getSnowBallType() == SnowBallType.SNOWMAN) {
                return true;
            }
        }
        return false;
    }

    /**
     * Reset a board of a determinate level
     */
    public void resetBoard() {
        this.board = new ArrayList<>();
        for (List<PositionContent> row : startedBoard) {
            this.board.add(new ArrayList<>(row));
        }

        this.monster = new Monster(startedMonster.getRow(), startedMonster.getCol());

        this.snowBalls = new ArrayList<>();
        for (SnowBall snowBall : startedSnowBalls) {
            this.snowBalls.add(new SnowBall(snowBall.getRow(), snowBall.getCol(), snowBall.getSnowBallType()));
        }
        this.moveCount = 0;
    }

    public int getMoveCount() {
        return this.moveCount;
    }

    public void saveHistory() {
        while (history.size() > stateIndex + 1) {
            history.remove(history.size() - 1);
        }
        GameState gameState = new GameState(monster.clone(), cloneSnowBalls(), cloneBoard(board));
        history.add(gameState);
        stateIndex++;
    }

    private List<SnowBall> cloneSnowBalls() {
        return snowBalls.stream().map(SnowBall::clone).collect(Collectors.toList());
    }

    public void undo() {
        if(stateIndex > 0) {
            stateIndex--;
            moveCount--;
            GameState gameState = history.get(stateIndex);
            monster = gameState.getMonster();
            snowBalls = gameState.getSnowBalls();
            board = gameState.getBoard();
        }
    }

    public void redo() {
        if(stateIndex < history.size() - 1) {
            stateIndex++;
            moveCount++;
            GameState gameState = history.get(stateIndex);
            monster = gameState.getMonster();
            snowBalls = gameState.getSnowBalls();
            board = gameState.getBoard();
        }
    }

    private List<List<PositionContent>> cloneBoard(List<List<PositionContent>> originalBoard) {
        board = new ArrayList<>();
        for (List<PositionContent> row : originalBoard) {
            board.add(new ArrayList<>(row));
        }
        return board;
    }
}

