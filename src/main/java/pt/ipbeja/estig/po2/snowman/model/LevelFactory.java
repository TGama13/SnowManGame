package pt.ipbeja.estig.po2.snowman.model;

import java.util.ArrayList;
import java.util.List;

public class LevelFactory {

    private static final PositionContent S = PositionContent.SNOW;
    private static final PositionContent NS = PositionContent.NO_SNOW;
    private static final PositionContent B = PositionContent.BLOCK;

    public static Level createLeve1() {
        List<List<PositionContent>> board = new ArrayList<>();
        board.add(new ArrayList<>(List.of(NS, NS, B, NS, NS)));
        board.add(new ArrayList<>(List.of(NS, B, NS, NS, NS)));
        board.add(new ArrayList<>(List.of(NS, NS , NS, NS, NS)));
        board.add(new ArrayList<>(List.of(NS, NS, NS, NS, NS)));
        board.add(new ArrayList<>(List.of(NS, NS, NS, NS, NS)));

        SnowBall small = new SnowBall(2, 1, SnowBallType.AVERAGE);
        SnowBall small1 = new SnowBall( 2, 3, SnowBallType.SMALL);
        SnowBall small2 = new SnowBall(3, 3, SnowBallType.BIG);
        List<SnowBall> snowBalls = new ArrayList<>();
        snowBalls.add(small);
        snowBalls.add(small1);
        snowBalls.add(small2);

        Monster monster = new Monster(0, 0);
        return new Level("Level 1 Easy", board, monster, snowBalls);
    }

    public static Level createLeve2() {
        List<List<PositionContent>> board = new ArrayList<>();
        board.add(new ArrayList<>(List.of(NS, NS, B, S, S)));
        board.add(new ArrayList<>(List.of(NS, B, S, S, NS)));
        board.add(new ArrayList<>(List.of(S, NS, NS, S, NS)));
        board.add(new ArrayList<>(List.of(NS, NS, S, NS, S)));
        board.add(new ArrayList<>(List.of(NS, NS, NS, S, S)));

        SnowBall small = new SnowBall(2, 1, SnowBallType.SMALL);
        SnowBall small1 = new SnowBall(2, 3, SnowBallType.SMALL);
        SnowBall small2 = new SnowBall(3, 3, SnowBallType.SMALL);
        List<SnowBall> snowBalls = new ArrayList<>();
        snowBalls.add(small);
        snowBalls.add(small1);
        snowBalls.add(small2);

        Monster monster = new Monster(0, 0);
        return new Level("Level 2 Medium", board, monster, snowBalls);
    }
}