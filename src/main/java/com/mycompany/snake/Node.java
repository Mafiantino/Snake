/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.snake;

/**
 *
 * @author sergarmed3
 */
public class Node {
    
    private int row;
    private int col;
    
    public Node(int row, int col){
        this.row = row;
        this.col = col;
    }
    
    public int getRow() { return row; }
    public int getCol() { return col; }
    
     public boolean equals(Node other){
        return this.row == other.getRow() && this.col == other.getCol();
    }
}
