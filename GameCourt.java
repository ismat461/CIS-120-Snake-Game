package org.cis120.snake;

/**
 * CIS 120 Game HW
 * (c) University of Pennsylvania
 * 
 * @version 2.1, Apr 2017
 */


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.*;
import java.util.LinkedList;

/**
 * GameCourt
 *
 * This class holds the primary game logic for how different objects interact
 * with one another. Take time to understand how the timer interacts with the
 * different methods and how it repaints the GUI on every tick().
 */
@SuppressWarnings("serial")
public class GameCourt extends JPanel {

    // the state of the game logic
    private SquareGrid grid;
    private SnakeBody snake;
    private SnakeBody loadSnake;
    private Prize prize;
    private static int score;
    private static Timer newTimer;
    private BufferedWriter bufferedWriter;
    private BufferedReader bufferedReader;

    private boolean playing = false; // whether the game is running
    private JLabel status; // Current status text, i.e. "Running..."


    // Game constants
    public static final int COURT_WIDTH = 300;
    public static final int COURT_HEIGHT = 300;
    public static final int SNAKE_VELOCITY = 20;

    // Update interval for timer, in milliseconds
    private int interval = 300;

    public GameCourt(JLabel status) {
        // creates border around the court area, JComponent method
        setBorder(BorderFactory.createLineBorder(Color.BLACK));

        // The timer is an object which triggers an action periodically with the
        // given INTERVAL. We register an ActionListener with this timer, whose
        // actionPerformed() method is called each time the timer triggers. We
        // define a helper method called tick() that actually does everything
        // that should be done in a single timestep.
        newTimer = new Timer(interval, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                tick();
            }
        });
        newTimer.start(); // MAKE SURE TO START THE TIMER!

        // Enable keyboard focus on the court area. When this component has the
        // keyboard focus, key events are handled by its key listener.
        setFocusable(true);

        // This key listener allows the square to move as long as an arrow key
        // is pressed, by changing the square's velocity accordingly. (The tick
        // method below actually moves the square.)
        addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_A && !(snake.getDirection() == Direction.RIGHT)) {
                    playing = true;
                    snake.setVx(-SNAKE_VELOCITY);
                    snake.setVy(0);
                    snake.setDirection(Direction.LEFT);
                } else if (e.getKeyCode() == KeyEvent.VK_D && !(snake.getDirection() ==
                                                                                Direction.LEFT)) {
                    playing = true;
                    snake.setVx(SNAKE_VELOCITY);
                    snake.setVy(0);
                    snake.setDirection(Direction.RIGHT);
                } else if (e.getKeyCode() == KeyEvent.VK_S && !(snake.getDirection() ==
                                                                                Direction.UP)) {
                    playing = true;
                    snake.setVy(SNAKE_VELOCITY);
                    snake.setVx(0);
                    snake.setDirection(Direction.DOWN);
                } else if (e.getKeyCode() == KeyEvent.VK_W && !(snake.getDirection() ==
                                                                                Direction.DOWN)) {
                    playing = true;
                    snake.setVy(-SNAKE_VELOCITY);
                    snake.setVx(0);
                    snake.setDirection(Direction.UP);
                }
            }

            public void keyReleased(KeyEvent e) {
                snake.setVx(snake.getVx());
                snake.setVy(snake.getVy());
            }
        });

        this.status = status;
    }

    /**
     * (Re-)set the game to its initial state.
     */
    public void reset() {
        grid = new SquareGrid(COURT_WIDTH, COURT_HEIGHT, Color.BLACK);
        snake = new SnakeBody(COURT_WIDTH,COURT_HEIGHT,Color.GREEN);
        prize = new Prize.NormalPrize(COURT_WIDTH, COURT_HEIGHT, 150, 150, Color.BLACK);
        playing = true;
        this.score = 0;
        interval = 300;
        snake.resetSelfIntersect();
        status.setText("Score: " + score);

        // Make sure that this component has the keyboard focus
        requestFocusInWindow();
    }

    /**
     * This method is called every time the timer defined in the constructor
     * triggers.
     */
    void tick() {
        if (playing) {
            // advance the snake
            snake.move();
            snake.doesSelfIntersect();
            // check if snake collides with prize
            if (snake.hitObj(prize)) {
                prize.collideEffect(snake, this);
                this.randomPrizeGenerator();
            }
            // update the panel text
            status.setText("Score: " + score);

            // check for the game end conditions
            if ((snake.hitWall() || snake.doesSelfIntersect())) {
                playing = false;
                status.setText("You lose! Your final score is " + score);
            }

            // update the display
            repaint();
        }
    }

    public int getInterval() {
        return newTimer.getDelay();
    }

    public void setInterval(int newInterval) {
        newTimer.setDelay(newInterval);
    }

    public boolean getPlaying() {
        return playing;
    }

    public Prize getPrize() {
        return prize;
    }

    private void randomPrizeGenerator() {
        double randomNumber = 0;
        randomNumber = Math.random();
        if ((0.0 <= randomNumber) && (randomNumber <= 0.5)) {
            prize = new Prize.NormalPrize(COURT_WIDTH, COURT_HEIGHT, 150, 150, Color.BLACK);
        } else if ((0.5 < randomNumber) && (randomNumber <= 0.7)) {
            prize = new Prize.IncrPrize(COURT_WIDTH, COURT_HEIGHT, 150, 150, Color.BLUE);
        } else if ((0.7 < randomNumber) && (randomNumber <= 0.9)) {
            prize = new Prize.SpeedPrize(COURT_WIDTH, COURT_HEIGHT, 150, 150, Color.PINK);

        }
        prize.randomize();

    }

    public void incrScore() {
        this.score += 1;
    }

    public void loadGame() {
        FileLineIterator fileLineIterator = new FileLineIterator("files/GameState.txt");
        this.bufferedReader = fileLineIterator.bufferedReader;
        SnakeBody newSnake = new SnakeBody(300, 300, Color.GREEN);
        LinkedList<Circle> snake2 = newSnake.getSnake();
        Prize newPrize = null;
        String string = "";
        int lineNumber = 1;

        // The tail element isn't being drawn properly
        while (fileLineIterator.hasNext()) {
            string = fileLineIterator.next();
            String[] stringArray = string.split(",");
            // Create circles and set their x positions as I iterate though the line
            if (lineNumber == 1) {
                for (int i = 0; i < stringArray.length; i++) {
                    System.out.println(stringArray.length);
                    Circle circle = new Circle(300, 300,
                            Integer.parseInt(stringArray[i]), 0, Color.GREEN);
                    snake2.add(circle);
                }
                lineNumber += 1;
            } else if (lineNumber == 2) {
                // Iterate through the linked list and set their y values
                for (int i = 0; i < stringArray.length; i++) {
                    snake2.get(i).setPy(Integer.parseInt(stringArray[i]));
                }
                lineNumber += 1;
            } else if (lineNumber == 3) {
                int newInterval = Integer.parseInt(string);
                newTimer = new Timer(newInterval, new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        tick();
                    }
                });
                lineNumber += 1;
            } else if (lineNumber == 4) {
                if (stringArray[5].equals("Normal")) {
                    newPrize = new Prize.NormalPrize(Integer.parseInt(stringArray[1]),
                            Integer.parseInt(stringArray[2]), Integer.parseInt(stringArray[3]),
                            Integer.parseInt(stringArray[4]), Color.BLACK);

                } else if (stringArray[5].equals("Incr")) {
                    newPrize = new Prize.IncrPrize(Integer.parseInt(stringArray[1]),
                            Integer.parseInt(stringArray[2]), Integer.parseInt(stringArray[3]),
                            Integer.parseInt(stringArray[4]), Color.BLUE);

                } else if (stringArray[5].equals("Speed")) {
                    newPrize = new Prize.SpeedPrize(Integer.parseInt(stringArray[1]),
                            Integer.parseInt(stringArray[2]), Integer.parseInt(stringArray[3]),
                            Integer.parseInt(stringArray[4]), Color.PINK);

                }
                lineNumber += 1;
            } else if (lineNumber == 5) {
                this.score = Integer.parseInt(string);
                lineNumber += 1;
            } else if (lineNumber == 6) {
                playing = Boolean.parseBoolean(string);
            }
        }

        grid = new SquareGrid(COURT_WIDTH, COURT_HEIGHT, Color.BLACK);
        snake = newSnake;
        prize = newPrize;
        snake.resetSelfIntersect();
        status.setText("Score: " + score);

        // Make sure that this component has the keyboard focus
        requestFocusInWindow();
        repaint();

    }

    public void saveGame() {
        try {
            FileWriter fileWriter = new FileWriter("files/GameState.txt");
            this.bufferedWriter = new BufferedWriter(fileWriter);

            this.bufferedWriter.write(snake.getSnakeXCoords());
            this.bufferedWriter.newLine();
            this.bufferedWriter.write(snake.getSnakeYCoords());
            this.bufferedWriter.newLine();
            // get the current time interval
            String strInterval = Integer.toString(this.getInterval());
            this.bufferedWriter.write(strInterval);
            this.bufferedWriter.newLine();
            // get the prize constructor
            this.bufferedWriter.write(prize.getPrizeConstructor());
            this.bufferedWriter.newLine();
            //get the current score
            String strScore = Integer.toString(this.score);
            this.bufferedWriter.write(strScore);
            this.bufferedWriter.newLine();
            // get if the user was still playing or not
            playing = false;
            this.bufferedWriter.write("" + playing);
            this.bufferedWriter.flush();
            this.bufferedWriter.close();
        } catch (IOException e) {
            System.out.print("Weird Error");
            return;
        }

    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        grid.draw(g);
        snake.draw(g);
        prize.draw(g);

    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(COURT_WIDTH, COURT_HEIGHT);
    }
}