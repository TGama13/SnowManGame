package pt.ipbeja.estig.po2.snowman.model;

import java.util.List;

public class Level {

    private List<List<PositionContent>> board;
    private Monster monster;
    private List<SnowBall> snowBalls;
    private String name;

    public Level(String name, List<List<PositionContent>> board, Monster monster, List<SnowBall> snowBalls) {
        this.name = name;
        this.board = board;
        this.monster = monster;
        this.snowBalls = snowBalls;
    }

    public List<List<PositionContent>> getBoard() {
        return board;
    }

    public Monster getMonster() {
        return monster;
    }

    public List<SnowBall> getSnowBalls() {
        return snowBalls;
    }

    public String toString() {
        return name;
    }

    public String getName() {
        return name;
    }
}