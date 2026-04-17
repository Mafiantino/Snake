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

    public Snake(int startRow, int startCol) {
        nodes = new ArrayList<>();
        nodes.add(new Node(startRow, startCol)); 
        direction = Direction.RIGHT;
        nodesToGrow = 0;
    }
    public boolean canMove(){
      return true;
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

