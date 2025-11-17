package org.cis120;
import org.cis120.snake.*;
import org.junit.jupiter.api.*;

import javax.swing.*;
import java.awt.*;

import static org.junit.jupiter.api.Assertions.*;

public class SnakeTest {
    @Test
    public void initialSnakePositionTest() {
        SnakeBody snake = new SnakeBody(300, 300, Color.GREEN);
        assertEquals(5, snake.getSnakeX());
        assertEquals(5, snake.getSnakeY());
    }
    @Test
    public void snakeMovePositionTest() {
        SnakeBody snake = new SnakeBody(300, 300, Color.GREEN);
        int oldX = snake.getSnakeX();
        int oldY = snake.getSnakeY();
        snake.setDirection(Direction.RIGHT);
        snake.move();
        int newX = snake.getSnakeX();
        int newY = snake.getSnakeY();

        int xChange = newX - oldX;
        int yChange = newY - oldY;
        System.out.println(xChange);
        assertTrue(xChange >= 20);
        assertEquals(20, yChange);

    }

    @Test
    public void snakeCollidesNormalPrizeTest() {
        final JLabel status = new JLabel("Running..");
        GameCourt court = new GameCourt(status);
        SnakeBody snake = new SnakeBody(300, 300, Color.GREEN);
        Prize prize = new Prize.NormalPrize(300, 300, 5, 5, Color.BLACK);
        assertTrue(snake.hitObj(prize));
        prize.collideEffect(snake, court);
        assertEquals(2, snake.getSize());
    }

    @Test
    public void snakeCollidesIncrPrizeTest() {
        final JLabel status = new JLabel("Running..");
        GameCourt court = new GameCourt(status);
        SnakeBody snake = new SnakeBody(300, 300, Color.GREEN);
        Prize prize = new Prize.IncrPrize(300, 300, 5, 5, Color.BLUE);
        assertTrue(snake.hitObj(prize));
        prize.collideEffect(snake, court);
        assertEquals(3, snake.getSize());
    }

    @Test
    public void snakeCollidesSpeedPrizeTest() {
        final JLabel status = new JLabel("Running..");
        GameCourt court = new GameCourt(status);
        SnakeBody snake = new SnakeBody(300, 300, Color.GREEN);
        Prize prize = new Prize.SpeedPrize(300, 300, 5, 5, Color.PINK);

        assertTrue(snake.hitObj(prize));
        prize.collideEffect(snake, court);
        assertEquals(295, court.getInterval());

    }


    @Test
    public void snakeSaveGameTest() {
        final JLabel status = new JLabel("Running..");
        GameCourt court = new GameCourt(status);
        court.saveGame();
        assertFalse(court.getPlaying());
    }

    @Test
    public void snakeLoadGameTest() {
        final JLabel status = new JLabel("Running..");
        GameCourt court = new GameCourt(status);
        Prize prize = new Prize.NormalPrize(300, 300, 5, 5, Color.BLACK);
        court.loadGame();
        Prize prize2 = court.getPrize();
        assertEquals(prize, prize2);

    }

    @Test
    public void saveMultipleTimesTest() {
        final JLabel status = new JLabel("Running..");
        GameCourt court = new GameCourt(status);
        court.saveGame();
        assertFalse(court.getPlaying());
        court.saveGame();
        assertFalse(court.getPlaying());
        court.saveGame();
        assertFalse(court.getPlaying());
    }

    @Test
    public void loadMultipleTimesTest() {
        final JLabel status = new JLabel("Running..");
        GameCourt court = new GameCourt(status);
        court.loadGame();
        assertFalse(court.getPlaying());
        court.loadGame();
        assertFalse(court.getPlaying());
        court.loadGame();
        assertFalse(court.getPlaying());

    }
}
