package org.cis120.snake;

import java.awt.*;

public class SquareGrid extends GameObj {
    private static final int INIT_POS_X = 0;
    private static final int INIT_POS_Y = 0;
    private static int courtWidth = 300;
    private static int courtHeight = 300;

    private Square [][] squareArray = new Square [10][10];

    private Color color;

    public SquareGrid(int courtWidth, int courtHeight, Color color) {
        super(0, 0, INIT_POS_X, INIT_POS_Y, courtWidth, courtWidth,
                courtWidth, courtHeight);
        this.color = color;
    }

    @Override
    public void draw(Graphics g) {
        int currX = 0;
        int currY = 0;
        g.setColor(this.color);

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                this.squareArray[i][j] = new Square(this.courtWidth, this.courtHeight,
                        currX, currY, this.color);
                this.squareArray[i][j].draw(g);
                currX += 30;
            }
            currX = 0;
            currY += 30;
        }
    }

}

