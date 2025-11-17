package org.cis120.snake;
/**
 * CIS 120 Game HW
 * (c) University of Pennsylvania
 * 
 * @version 2.1, Apr 2017
 */

// imports necessary libraries for Java swing


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Game Main class that specifies the frame and widgets of the GUI
 */
public class RunSnake implements Runnable {
    public void run() {
        // NOTE : recall that the 'final' keyword notes immutability even for
        // local variables.

        // Top-level frame in which game components live.
        // Be sure to change "TOP LEVEL FRAME" to the name of your game
        final JFrame frame = new JFrame("Snake");
        frame.setLocation(300, 300);

        // Status panel
        final JPanel status_panel = new JPanel();
        frame.add(status_panel, BorderLayout.SOUTH);
        final JLabel status = new JLabel("Running..");
        status_panel.add(status);

        JOptionPane.showMessageDialog(frame, "To move press WASD to move the snake Up/Left/"
                        +
                        "Down/Right respectively. " +
                        "\nThe normal prize gives you a point." +
                        "\nThe blue prize gives you two points." +
                        "\nThe pink prize gives you a point and increases the speed of the game." +
                        "\nHitting yourself or the walls will result in a game over." +
                        "\nClicking the save button will save your progress and pause the game." +
                        "\nLoading the game will load your saved game. Press WASD to start the game"
                        + " again.",
                    "Instructions",
                JOptionPane.INFORMATION_MESSAGE);

        // Main playing area
        final GameCourt court = new GameCourt(status);
        frame.add(court, BorderLayout.CENTER);

        // Reset button, Load Button, and Save Button
        final JPanel control_panel = new JPanel();
        frame.add(control_panel, BorderLayout.NORTH);


        // Note here that when we add an action listener to the reset button, we
        // define it as an anonymous inner class that is an instance of
        // ActionListener with its actionPerformed() method overridden. When the
        // button is pressed, actionPerformed() will be called.
        final JButton reset = new JButton("Restart");
        reset.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                court.reset();
            }
        });

        final JButton load = new JButton("Load Game");
        load.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                court.loadGame();
            }
        });

        final JButton save = new JButton("Save Game");
        save.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                court.saveGame();
            }
        });

        control_panel.add(load);
        control_panel.add(reset);
        control_panel.add(save);

        // Put the frame on the screen
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        // Start game
        court.reset();
    }
}