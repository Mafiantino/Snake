/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.snake;

/**
 *
 * @author sergarmed3 import javax.swing.*; import java.awt.event.*;
 *
 */
import com.sun.source.tree.BreakTree;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class Board extends JPanel implements ActionListener {

    private Snake snake;
    private Snake snake1;
    public boolean multiplayer;
    private Food food;
    private SpecialFood specialFood;
    private Timer timer;
    public static final int NUM_ROWS = 20;
    public static final int NUM_COLS = 20;
    private int cont;
    private GameOverDialog gameOverDialog;

    public Board() {
        timer = new Timer(150, this);

        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_UP:
                        snake.setDirection(Direction.UP);
                        break;
                    case KeyEvent.VK_DOWN:
                        snake.setDirection(Direction.DOWN);
                        break;
                    case KeyEvent.VK_LEFT:
                        snake.setDirection(Direction.LEFT);
                        break;
                    case KeyEvent.VK_RIGHT:
                        snake.setDirection(Direction.RIGHT);
                        break;
                }
            }
        });

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (multiplayer) {
                    switch (e.getKeyCode()) {
                        case KeyEvent.VK_W:
                            snake1.setDirection(Direction.UP);
                            break;
                        case KeyEvent.VK_S:
                            snake1.setDirection(Direction.DOWN);
                            break;
                        case KeyEvent.VK_A:
                            snake1.setDirection(Direction.LEFT);
                            break;
                        case KeyEvent.VK_D:
                            snake1.setDirection(Direction.RIGHT);
                            break;
                    }
                }
            }
        }
        );

    }

    public void setGameOverDialog(GameOverDialog gm) {
        this.gameOverDialog = gm;
    }

    public void initGame() {
        snake = new Snake(5, 5);
        generateFood();
        timer.start();
        cont = 0;
        requestFocus();
        if (multiplayer) {
            snake1 = new Snake(15, 15);
            snake1.setDirection(Direction.LEFT);
        }
    }

    private void generateFood() {
        Random r = new Random();
        food = new Food(r.nextInt(20), r.nextInt(20));
    }

    private void generateSpecialFood() {
        Random r = new Random();
        specialFood = new SpecialFood(r.nextInt(20), r.nextInt(20));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Node head = snake.getNodes().get(0);

        if (head.getRow() == food.getRow() && head.getCol() == food.getCol()) {
            snake.addGrowth(1);
            generateFood();
            cont++;
            if (cont == 3) {
                generateSpecialFood();
                cont = 0;
            }
        }
        if (specialFood != null) {
            if (head.getRow() == specialFood.getRow() && head.getCol() == specialFood.getCol()) {
                snake.addGrowth(3);
                cont = 0;
                generateFood();
                specialFood = null;
            }
        }
        if (snake.canMove()) {
            if (multiplayer) {
                if (snake.collidesWith(snake1) == false) {
                    snake.move();
                }
            } else {
                snake.move();
            }

        } else {
            timer.stop();
            gameOverDialog.setSize(new Dimension(400, 300));
            gameOverDialog.setLocationRelativeTo(null);
            gameOverDialog.setVisible(true);
        }
        repaint();

        if (multiplayer) {
            Node head1 = snake1.getNodes().get(0);

            if (head1.getRow() == food.getRow() && head1.getCol() == food.getCol()) {
                snake1.addGrowth(1);
                generateFood();
                cont++;
                if (cont == 3) {
                    generateSpecialFood();
                    cont = 0;
                }
            }
            if (specialFood != null) {
                if (head1.getRow() == specialFood.getRow() && head1.getCol() == specialFood.getCol()) {
                    snake1.addGrowth(3);
                    cont = 0;
                    generateFood();
                    specialFood = null;
                }
            }
            if (snake1.canMove() && snake1.collidesWith(snake) == false) {
                snake1.move();
            } else {
                timer.stop();
                gameOverDialog.setSize(new Dimension(400, 300));
                gameOverDialog.setLocationRelativeTo(null);
                gameOverDialog.setVisible(true);
                int i = getWhoWins();
                gameOverDialog.winner(i);
            }
            repaint();
        }

    }

    public void setMultiplayer() {
        this.multiplayer = true;

    }

    private int squareWidth() {
        return getWidth() / NUM_COLS;
    }

    private int squareHeight() {
        return getHeight() / NUM_ROWS;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.RED);
        if (food != null) {
            g.fillOval(food.getCol() * squareWidth(), food.getRow() * squareHeight(), squareWidth(), squareHeight());
        }

        g.setColor(Color.BLACK);
        if (specialFood != null) {
            g.fillOval(specialFood.getCol() * squareWidth(), specialFood.getRow() * squareHeight(), squareWidth(), squareHeight());
        }

        g.setColor(Color.GREEN);
        for (Node n : snake.getNodes()) {

            System.out.println(n.getRow() + "," + n.getCol());
            g.fillRect(n.getCol() * squareWidth(), n.getRow() * squareHeight(), squareWidth(), squareHeight());
        }

        if (multiplayer) {
            g.setColor(Color.BLUE);
            for (Node n1 : snake1.getNodes()) {

                System.out.println(n1.getRow() + "," + n1.getCol());
                g.fillRect(n1.getCol() * squareWidth(), n1.getRow() * squareHeight(), squareWidth(), squareHeight());
            }
        }
        Toolkit.getDefaultToolkit().sync();
    }

    public void setTimerDelay(int ms) {
        if (timer != null) {
            timer.setInitialDelay(ms);
            timer.setDelay(ms);
            timer.restart();
        }
    }

    public int getWhoWins() {
        if (multiplayer) {
            boolean snake1CanMove = snake.canMove();
            boolean snake2CanMove = snake1.canMove();

            if (!snake1CanMove && !snake2CanMove) {
                return 3;
            }

            if (!snake1CanMove) {
                return 2;
            }

            if (!snake2CanMove) {
                return 1;
            }
        }
        return 0;
    }

}
