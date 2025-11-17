package org.cis120.snake;
import java.awt.*;

public abstract class Prize extends GameObj {
    public static final int SIZE = 30;
    private Color color;
    private final int COURT_WIDTH = 300;
    private final int COURT_HEIGHT = 300;

    public Prize(int courtWidth, int courtHeight, int px, int py, Color color) {
        super(0, 0, px, py, SIZE, SIZE, courtWidth, courtHeight);
        this.color = color;
    }

    public void randomize() {
        int randomX = (int) (Math.random() * 11);
        int randomY = (int) (Math.random() * 11);
        this.setPx(randomX * 30);
        this.setPy(randomY * 30);
    }

    public String getPrizeConstructor() {
        String prizeConstructor = "";
        prizeConstructor = "g" + "," + this.COURT_WIDTH + "," + this.COURT_HEIGHT + "," +
                            this.getPx() + "," + this.getPy() + "," + this.getStringIdentity();
        return prizeConstructor;
    }

    public abstract void collideEffect(SnakeBody snake, GameCourt court);

    public abstract String getStringIdentity();

    @Override
    public void draw(Graphics g) {
        g.setColor(this.color);
        g.fillOval(this.getPx(), this.getPy(), this.getWidth(), this.getHeight());
    }

    // command subclasses
    public static class NormalPrize extends Prize {
        public static final int SIZE = 30;
        private Color color;
        private String identity = "Normal";

        public NormalPrize(int courtWidth, int courtHeight, int px, int py, Color color) {
            super(courtWidth, courtHeight, px, py, color);
            this.color = color;
        }

        @Override
        public void collideEffect(SnakeBody snake, GameCourt court) {
            court.incrScore();
            this.randomize();
            snake.incrSnake();
        }

        @Override
        public String getStringIdentity() {
            return identity;
        }
    }

    public static class IncrPrize extends Prize {
        public static final int SIZE = 30;
        private Color color;
        private String identity = "Incr";

        public IncrPrize(int courtWidth, int courtHeight, int px, int py, Color color) {
            super(courtWidth, courtHeight, px, py, color);
            this.color = color;
        }

        @Override
        public void collideEffect(SnakeBody snake, GameCourt court) {
            court.incrScore();
            court.incrScore();
            snake.incrSnake();
            snake.incrSnake();
            this.randomize();
        }

        @Override
        public String getStringIdentity() {
            return identity;
        }
    }

    public static class SpeedPrize extends Prize {
        public static final int SIZE = 30;
        private Color color;
        private String identity = "Speed";

        public SpeedPrize(int courtWidth, int courtHeight, int px, int py, Color color) {
            super(courtWidth, courtHeight, px, py, color);
            this.color = color;
        }

        @Override
        public void collideEffect(SnakeBody snake, GameCourt court) {
            court.incrScore();
            this.randomize();
            snake.incrSnake();
            court.setInterval(court.getInterval() - 5);
        }

        @Override
        public String getStringIdentity() {
            return identity;
        }
    }
}
