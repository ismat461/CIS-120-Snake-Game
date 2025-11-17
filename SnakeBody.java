package org.cis120.snake;
import java.util.LinkedList;
import java.awt.*;

public class SnakeBody extends GameObj {

    private LinkedList<Circle> snakeBody = new LinkedList<>();
    private Color color;
    private final int CIRCLE_WIDTH = 20;
    private final int CIRCLE_HEIGHT = 20;
    private final int COURT_WIDTH = 300;
    private final int COURT_HEIGHT = 300;
    private boolean selfIntersect = false;
    private int width;
    private int height;

    public SnakeBody(int courtWidth, int courtHeight, Color color) {
        super(0, 0, 5, 5, 20, 20, courtWidth,
                courtHeight);
        this.color = color;
        this.width = 20;
        this.height = 20;

        Circle circle = new Circle(courtWidth, courtHeight, 5, 5, this.color);
        snakeBody.add(circle);
    }

    public void incrSnake() {
        Circle lastElement = snakeBody.getLast();
        Circle head = snakeBody.getFirst();
        int newPx = 0;
        int newPy = 0;

        if (head.getDirection() == Direction.UP) {
            newPx = lastElement.getPx();
            newPy = lastElement.getPy() + CIRCLE_HEIGHT;
            this.setDirection(Direction.UP);
        } else if (head.getDirection() == Direction.DOWN) {
            newPx = lastElement.getPx();
            newPy = lastElement.getPy() - CIRCLE_HEIGHT;
            this.setDirection(Direction.DOWN);
        }

        if (head.getDirection() == Direction.LEFT) {
            newPx = lastElement.getPx() + CIRCLE_WIDTH;
            newPy = lastElement.getPy();
            this.setDirection(Direction.LEFT);
        } else if (head.getDirection() == Direction.RIGHT) {
            newPx = lastElement.getPx() - CIRCLE_WIDTH;
            newPy = lastElement.getPy();
            this.setDirection(Direction.RIGHT);
        }


        Circle newElement = new Circle(300, 300, newPx, newPy, Color.WHITE);

        newElement.setPx(newPx);
        newElement.setPy(newPy);
        newElement.setColor(this.color);

        snakeBody.add(newElement);
        this.width += 20;
    }

    public void setDirection(Direction dir) {
        Circle head = snakeBody.getFirst();
        head.setDirection(dir);
    }

    public Direction getDirection() {
        return snakeBody.getFirst().getDirection();
    }

    public int getSnakeX() {
        Circle head = snakeBody.getFirst();
        return head.getPx();
    }

    public int getSnakeY() {
        Circle head = snakeBody.getFirst();
        return head.getPx();
    }


    public boolean doesSelfIntersect() {
        LinkedList<Circle> copy = (LinkedList<Circle>) snakeBody.clone();
        Circle head = snakeBody.getFirst();
        copy.removeFirst();
        for (Circle tail : copy) {
            if (head.hitObj(tail)) {
                this.selfIntersect = true;
            }
        }
        return selfIntersect;
    }

    public LinkedList<Circle> getSnake() {
        return snakeBody;
    }


    public String getSnakeXCoords() {
        String snakeXCoords = "";

        for (Circle snakeBody : snakeBody) {
            snakeXCoords += snakeBody.getPx() + ",";
        }
        return snakeXCoords;
    }

    public String getSnakeYCoords() {
        String snakeYCoords = "";

        for (Circle snakeBody : snakeBody) {
            snakeYCoords += snakeBody.getPy() + ",";
        }
        return snakeYCoords;
    }

    public int getSize() {
        return snakeBody.size();
    }

    public void resetSelfIntersect() {
        this.selfIntersect = false;
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(this.color);
        for (Circle snakeBody : snakeBody) {
            g.fillOval(snakeBody.getPx(), snakeBody.getPy(), snakeBody.getWidth(),
                    snakeBody.getHeight());
        }
    }

    @Override
    public void move() {
        Circle head = snakeBody.getFirst();
        int newPx = 5;
        int newPy = 5;
        for (Circle circles : snakeBody) {
            newPx = circles.getPx();
            newPy = circles.getPy();
        }
        Circle lastElement = null;
        Circle currHead = snakeBody.getFirst();
        if (snakeBody.size() > 1) {
            lastElement = snakeBody.removeLast();
            if (currHead.getDirection() == Direction.UP) {
                newPx = currHead.getPx();
                newPy = currHead.getPy() - CIRCLE_HEIGHT;
            }
            if (currHead.getDirection() == Direction.DOWN) {
                newPx = currHead.getPx();
                newPy = currHead.getPy() + CIRCLE_HEIGHT;
            }
            if (currHead.getDirection() == Direction.LEFT) {
                newPx = currHead.getPx() - CIRCLE_WIDTH;
                newPy = currHead.getPy() ;
            }
            if (currHead.getDirection() == Direction.RIGHT) {
                newPx = currHead.getPx() + CIRCLE_WIDTH;
                newPy = currHead.getPy();
            }

            lastElement.setPx(newPx);
            lastElement.setPy(newPy);

            snakeBody.addFirst(lastElement);
            lastElement.setDirection(currHead.getDirection());
            this.width += 20;
        } else {
            newPx = head.getPx() + this.getVx();
            newPy = head.getPy() + this.getVy();
            currHead.setPx(newPx);
            currHead.setPy(newPy);
        }
    }


    @Override
    public boolean hitWall() {
        return snakeBody.getFirst().hitWall();
    }

    @Override
    public boolean hitObj(GameObj that) {
        return snakeBody.getFirst().hitObj(that);
    }

}

