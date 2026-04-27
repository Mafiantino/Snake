/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.snake;

import java.util.List;

/**
 *
 * @author sergarmed3
 */
import java.util.ArrayList;
import java.util.List;

public class Snake {
    private List<Node> nodes;
    private Direction direction;
    private int nodesToGrow;
    private boolean multiplayer;

    public Snake(int startRow, int startCol) {
        nodes = new ArrayList<>();
        nodes.add(new Node(startRow, startCol)); 
        direction = Direction.RIGHT;
        nodesToGrow = 0;
    }

    public void move() {
        Node head = nodes.get(0);
        int newRow = head.getRow();
        int newCol = head.getCol();

        if (direction == Direction.UP) newRow--;
        else if (direction == Direction.DOWN) newRow++;
        else if (direction == Direction.LEFT) newCol--;
        else if (direction == Direction.RIGHT) newCol++;

        nodes.add(0, new Node(newRow, newCol));

        if (nodesToGrow > 0) {
            nodesToGrow--; 
        } else {
            nodes.remove(nodes.size() - 1); 
        }
    }
    
    public boolean canMove() {
        int row = nodes.getFirst().getRow();
        int col = nodes.getFirst().getCol();
        Node node = null;
        switch (direction) {
            case UP:
                node = new Node(row - 1, col);
                break;
            case DOWN:
                node = new Node(row + 1, col);
                break;
            case LEFT:
                node = new Node(row, col - 1);
                break;
            case RIGHT:
                node = new Node(row, col + 1);
                break;
        }
        if (node.getRow() < 0 || node.getRow() >= Board.NUM_ROWS ||node.getCol() < 0 || node.getCol() >= Board.NUM_COLS || colidesWithItself(node)) {
            return false;
        }
                
        return true;
    }
    
    public boolean collidesWith(Snake s2) {
    Node headS1 = nodes.get(0);
    
    for (Node nodeS2 : s2.getNodes()) {
        if (headS1.equals(nodeS2)) {
            return true; 
        }
    }
    return false;
}
    
    public boolean colidesWithItself(Node nodeX) {
        for (Node node: nodes) {
            if (nodeX.getRow() == node.getRow() && nodeX.getCol() == node.getCol()) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public String toString(){
        return "(" + nodes.getFirst().getRow() + "," + nodes.getFirst().getCol() + ")";
    }

    public void addGrowth(int amount) {
        this.nodesToGrow += amount;
    }

    public List<Node> getNodes() { return nodes; }
    public void setDirection(Direction direction) { this.direction = direction; }
    public Direction getDirection() { return direction; }
}

