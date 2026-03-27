/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.snake;

import javax.swing.JLabel;

/**
 *
 * @author sergarmed3
 */
public class Scoreboard implements Incrementer {
    private int score;
    public Scoreboard() {
        initComponents();
        score = 0;
        incrementScore(0);
    }
    
    public void incrementScore(int increment) {
        score += increment;
        jLabel1.setText("Score: " + score);
    }

  
    @SuppressWarnings("unchecked")                        
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();

        jLabel1.setText("jLabel1");
        add(jLabel1);
    }                        
                     
    private javax.swing.JLabel jLabel1;
                  

    @Override
    public void reset() {
        score = 0;
        incrementScore(0);
    }

    
}
