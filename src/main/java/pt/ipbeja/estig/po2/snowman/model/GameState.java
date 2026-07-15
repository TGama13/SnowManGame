package pt.ipbeja.estig.po2.snowman.model;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class GameState {

    private Monster monster;
    private List<SnowBall> snowBalls;
    private List<List<PositionContent>> board;

    public GameState(Monster monster, List<SnowBall> snowBalls, List<List<PositionContent>> board) {
        this.monster = monster;
        this.snowBalls = snowBalls;
        this.board = board;
    }

    public Monster getMonster() {
        return monster;
    }

    public List<SnowBall> getSnowBalls() {
        return snowBalls;
    }

    public List<List<PositionContent>> getBoard() {
        return board;
    }
}
