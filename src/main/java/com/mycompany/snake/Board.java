/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.snake;

/**
 *
 * @author sergarmed3
import javax.swing.*;
import java.awt.event.*;

*/
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class Board extends JPanel implements ActionListener {
    private Snake snake;
    private Food food;
    private Timer timer;
    private final int TILE_SIZE = 20; 

    public Board() {
        snake = new Snake(10, 10);
        generateFood();
        timer = new Timer(150, this); 
        timer.start();
        
       
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch(e.getKeyCode()) {
                    case KeyEvent.VK_UP -> snake.setDirection(Direction.UP);
                    case KeyEvent.VK_DOWN -> snake.setDirection(Direction.DOWN);
                    case KeyEvent.VK_LEFT -> snake.setDirection(Direction.LEFT);
                    case KeyEvent.VK_RIGHT -> snake.setDirection(Direction.RIGHT);
                }
            }
        });
    }

    private void generateFood() {
        Random r = new Random();
        food = new Food(r.nextInt(20), r.nextInt(20));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Node head = snake.getNodes().get(0);
        
        
        if (head.getRow() == food.getRow() && head.getCol() == food.getCol()) {
            snake.addGrowth(1); 
            generateFood();
        }

        snake.move();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
 
        g.setColor(Color.RED);
        g.fillOval(food.getCol() * TILE_SIZE, food.getRow() * TILE_SIZE, TILE_SIZE, TILE_SIZE);
        
       
        g.setColor(Color.GREEN);
        for (Node n : snake.getNodes()) {
            g.fillRect(n.getCol() * TILE_SIZE, n.getRow() * TILE_SIZE, TILE_SIZE, TILE_SIZE);
        }
    }
}
