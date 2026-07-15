package pt.ipbeja.estig.po2.snowman.model;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class BoardModelTest {

    @Test
    void testMonsterToTheLeft() {
        Monster monster = new Monster(1, 1);
        List<List<PositionContent>> board = new ArrayList<>();
        List<SnowBall> snowBalls = new ArrayList<>();
        BoardModel boardModel = new BoardModel(board, monster, snowBalls);

        board.add(List.of(PositionContent.NO_SNOW, PositionContent.NO_SNOW, PositionContent.NO_SNOW));
        board.add(List.of(PositionContent.NO_SNOW, PositionContent.NO_SNOW, PositionContent.NO_SNOW));
        board.add(List.of(PositionContent.NO_SNOW, PositionContent.NO_SNOW, PositionContent.NO_SNOW));

        boardModel.moveMonster(Direction.left);

        assertEquals(1, monster.getRow());
        assertEquals(0, monster.getCol());
    }

    @Test
    void testMonsterToTheRight() {
        Monster monster = new Monster(1, 1);
        List<List<PositionContent>> board = new ArrayList<>();
        List<SnowBall> snowBalls = new ArrayList<>();
        BoardModel boardModel = new BoardModel(board, monster, snowBalls);

        board.add(List.of(PositionContent.NO_SNOW, PositionContent.NO_SNOW, PositionContent.NO_SNOW));
        board.add(List.of(PositionContent.SNOW, PositionContent.SNOW, PositionContent.SNOW));
        board.add(List.of(PositionContent.NO_SNOW, PositionContent.NO_SNOW, PositionContent.NO_SNOW));

        boardModel.moveMonster(Direction.right);

        assertEquals(1, monster.getRow());
        assertEquals(2, monster.getCol());
    }

    @Test
    void testMonsterToTheFront() {
        Monster monster = new Monster(1, 1);
        List<List<PositionContent>> board = new ArrayList<>();
        List<SnowBall> snowBalls = new ArrayList<>();
        BoardModel boardModel = new BoardModel(board, monster, snowBalls);

        board.add(List.of(PositionContent.NO_SNOW, PositionContent.NO_SNOW, PositionContent.NO_SNOW));
        board.add(List.of(PositionContent.NO_SNOW, PositionContent.NO_SNOW, PositionContent.NO_SNOW));
        board.add(List.of(PositionContent.NO_SNOW, PositionContent.NO_SNOW, PositionContent.NO_SNOW));

        boardModel.moveMonster(Direction.front);

        assertEquals(2, monster.getRow());
        assertEquals(1, monster.getCol());
    }

    @Test
    void testMonsterToTheBehind() {
        Monster monster = new Monster(1, 1);
        List<List<PositionContent>> board = new ArrayList<>();
        List<SnowBall> snowBalls = new ArrayList<>();
        BoardModel boardModel = new BoardModel(board, monster, snowBalls);

        board.add(List.of(PositionContent.NO_SNOW, PositionContent.NO_SNOW, PositionContent.NO_SNOW));
        board.add(List.of(PositionContent.NO_SNOW, PositionContent.NO_SNOW, PositionContent.NO_SNOW));
        board.add(List.of(PositionContent.NO_SNOW, PositionContent.NO_SNOW, PositionContent.NO_SNOW));

        boardModel.moveMonster(Direction.behind);

        assertEquals(0, monster.getRow());
        assertEquals(1, monster.getCol());
    }

    @Test
    void testCreateAverageSnowball() {
        List<List<PositionContent>> board = new ArrayList<>();
        board.add(new ArrayList<>(List.of(PositionContent.NO_SNOW, PositionContent.NO_SNOW, PositionContent.NO_SNOW)));
        board.add(new ArrayList<>(List.of(PositionContent.SNOW, PositionContent.SNOW, PositionContent.SNOW)));
        board.add(new ArrayList<>(List.of(PositionContent.NO_SNOW, PositionContent.NO_SNOW, PositionContent.NO_SNOW)));

        Monster monster = new Monster(1, 0);

        List<SnowBall> snowBalls = new ArrayList<>();
        SnowBall ball = new SnowBall(1, 1, SnowBallType.SMALL);
        snowBalls.add(ball);

        BoardModel boardModel = new BoardModel(board, monster, snowBalls);

        boardModel.moveMonster(Direction.right);

        assertEquals(1, ball.getRow());
        assertEquals(2, ball.getCol());
        assertEquals(SnowBallType.AVERAGE, ball.getSnowBallType());
        assertEquals(PositionContent.NO_SNOW, board.get(1).get(1));
    }

    @Test
    void testCreatBigSnowBall() {
        List<List<PositionContent>> board = new ArrayList<>();
        board.add(new ArrayList<>(List.of(PositionContent.NO_SNOW, PositionContent.NO_SNOW, PositionContent.NO_SNOW)));
        board.add(new ArrayList<>(List.of(PositionContent.SNOW, PositionContent.SNOW, PositionContent.SNOW)));
        board.add(new ArrayList<>(List.of(PositionContent.NO_SNOW, PositionContent.NO_SNOW, PositionContent.NO_SNOW)));

        Monster monster = new Monster(1, 0);

        List<SnowBall> snowBalls = new ArrayList<>();
        SnowBall ball = new SnowBall(1, 1, SnowBallType.AVERAGE);
        snowBalls.add(ball);

        BoardModel boardModel = new BoardModel(board, monster, snowBalls);

        boardModel.moveMonster(Direction.right);

        assertEquals(1, ball.getRow());
        assertEquals(2, ball.getCol());
        assertEquals(SnowBallType.BIG, ball.getSnowBallType());
        assertEquals(PositionContent.NO_SNOW, board.get(1).get(1));
    }

    @Test
    void testMaintainBigSnowball() {
        List<List<PositionContent>> board = new ArrayList<>();
        board.add(new ArrayList<>(List.of(PositionContent.NO_SNOW, PositionContent.NO_SNOW, PositionContent.NO_SNOW)));
        board.add(new ArrayList<>(List.of(PositionContent.SNOW, PositionContent.SNOW, PositionContent.SNOW)));
        board.add(new ArrayList<>(List.of(PositionContent.NO_SNOW, PositionContent.NO_SNOW, PositionContent.NO_SNOW)));

        Monster monster = new Monster(1, 0);

        List<SnowBall> snowBalls = new ArrayList<>();
        SnowBall ball = new SnowBall(1, 1, SnowBallType.BIG);
        snowBalls.add(ball);

        BoardModel boardModel = new BoardModel(board, monster, snowBalls);

        boardModel.moveMonster(Direction.right);

        assertEquals(1, ball.getRow());
        assertEquals(2, ball.getCol());
        assertEquals(SnowBallType.BIG, ball.getSnowBallType());
        assertEquals(PositionContent.SNOW, board.get(1).get(2));
    }

    @Test
    void testAverageBigSnowman() {
        List<List<PositionContent>> board = new ArrayList<>();
        board.add(new ArrayList<>(List.of(PositionContent.NO_SNOW, PositionContent.NO_SNOW, PositionContent.NO_SNOW)));
        board.add(new ArrayList<>(List.of(PositionContent.NO_SNOW, PositionContent.NO_SNOW, PositionContent.NO_SNOW)));
        board.add(new ArrayList<>(List.of(PositionContent.NO_SNOW, PositionContent.NO_SNOW, PositionContent.NO_SNOW)));

        Monster monster = new Monster(1, 0);

        List<SnowBall> snowBalls = new ArrayList<>();
        SnowBall averageBall = new SnowBall(1, 1, SnowBallType.AVERAGE);
        SnowBall bigBall = new SnowBall(1, 2, SnowBallType.BIG);
        snowBalls.add(averageBall);
        snowBalls.add(bigBall);

        BoardModel boardModel = new BoardModel(board, monster, snowBalls);

        boardModel.moveMonster(Direction.right);

        SnowBall resultSnowBall = boardModel.getSnowBall(1, 2);
        assertEquals(SnowBallType.BIG_AVERAGE, resultSnowBall.getSnowBallType());
    }

    @Test
    void testCompleteSnowman() {
        List<List<PositionContent>> board = new ArrayList<>();
        board.add(new ArrayList<>(List.of(PositionContent.NO_SNOW, PositionContent.NO_SNOW, PositionContent.NO_SNOW, PositionContent.NO_SNOW, PositionContent.NO_SNOW)));
        board.add(new ArrayList<>(List.of(PositionContent.NO_SNOW, PositionContent.NO_SNOW, PositionContent.NO_SNOW, PositionContent.NO_SNOW, PositionContent.NO_SNOW)));
        board.add(new ArrayList<>(List.of(PositionContent.NO_SNOW, PositionContent.NO_SNOW, PositionContent.NO_SNOW, PositionContent.NO_SNOW, PositionContent.NO_SNOW)));

        Monster monster = new Monster(1, 0);

        SnowBall smallBall = new SnowBall(1, 3, SnowBallType.SMALL);
        SnowBall averageBall = new SnowBall(1, 1, SnowBallType.AVERAGE);
        SnowBall bigBall = new SnowBall(1, 2, SnowBallType.BIG);
        List<SnowBall> snowBalls = new ArrayList<>(List.of(smallBall, averageBall, bigBall));

        BoardModel boardModel = new BoardModel(board, monster, snowBalls);

        boardModel.moveMonster(Direction.right);
        boardModel.moveMonster(Direction.front);
        boardModel.moveMonster(Direction.right);
        boardModel.moveMonster(Direction.right);
        boardModel.moveMonster(Direction.right);
        boardModel.moveMonster(Direction.behind);
        boardModel.moveMonster(Direction.left);

        assertEquals(PositionContent.SNOWMAN, board.get(1).get(2));
        SnowBall snowMan = boardModel.getSnowBall(1, 2);
        assertNotNull(snowMan);
        assertEquals(SnowBallType.SNOWMAN, snowMan.getSnowBallType());
        assertEquals(1, boardModel.getSnowBalls().size());
    }

    @Test
    void testAverageSmallSnowBall() {
        List<List<PositionContent>> board = new ArrayList<>();
        board.add(new ArrayList<>(List.of(PositionContent.NO_SNOW, PositionContent.NO_SNOW, PositionContent.NO_SNOW)));

        Monster monster = new Monster(0, 0);

        SnowBall smallBall = new SnowBall(0, 1, SnowBallType.SMALL);
        SnowBall averageBall = new SnowBall(0, 2, SnowBallType.AVERAGE);
        List<SnowBall> snowBalls = new ArrayList<>(List.of(smallBall, averageBall));

        BoardModel boardModel = new BoardModel(board, monster, snowBalls);

        boardModel.moveMonster(Direction.right);


        SnowBall result = boardModel.getSnowBall(0, 2);
        assertEquals(SnowBallType.AVERAGE_SMALL, result.getSnowBallType());
        assertEquals(1, boardModel.getSnowBalls().size());
        assertNotNull(result);
    }

    @Test
    void testBigSmallSnowBall() {
        List<List<PositionContent>> board = new ArrayList<>();
        board.add(new ArrayList<>(List.of(PositionContent.NO_SNOW, PositionContent.NO_SNOW, PositionContent.NO_SNOW)));

        Monster monster = new Monster(0, 0);

        SnowBall bigBall = new SnowBall(0, 2, SnowBallType.BIG);
        SnowBall averageBall = new SnowBall(0, 1, SnowBallType.SMALL);
        List<SnowBall> snowBalls = new ArrayList<>(List.of(bigBall, averageBall));

        BoardModel boardModel = new BoardModel(board, monster, snowBalls);

        boardModel.moveMonster(Direction.right);

        SnowBall result = boardModel.getSnowBall(0, 2);
        assertEquals(SnowBallType.BIG_SMALL, result.getSnowBallType());
        assertEquals(1, boardModel.getSnowBalls().size());
        assertNotNull(result);
    }
}