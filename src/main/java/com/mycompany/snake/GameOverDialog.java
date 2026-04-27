/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package com.mycompany.snake;

import java.awt.Component;
import java.awt.Dialog;

public class GameOverDialog extends javax.swing.JDialog implements GameOverInterface {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(GameOverDialog.class.getName());
    
    public GameOverDialog(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        setLocationRelativeTo(null);
        P1Wins.setVisible(false);
        P2Wins.setVisible(false);
        Tietxt.setVisible(false);
    }
    
    public GameOverDialog() {
        super();
        setLocationRelativeTo(null);
    }
    
    @Override
    public void setVisible(Component component) {
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jButtonNewGame = new javax.swing.JButton();
        jButtonQuit = new javax.swing.JButton();
        P1Wins = new javax.swing.JLabel();
        P2Wins = new javax.swing.JLabel();
        Tietxt = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Liberation Sans", 0, 36)); // NOI18N
        jLabel1.setText("Game Over");

        jButtonNewGame.setText("New game");
        jButtonNewGame.addActionListener(this::jButtonNewGameActionPerformed);

        jButtonQuit.setText("Quit");
        jButtonQuit.addActionListener(this::jButtonQuitActionPerformed);

        P1Wins.setText("Player 1 Wins!!!");

        P2Wins.setText("Player 2 Wins!!!");

        Tietxt.setText("Tie!!!!");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(47, 47, 47)
                .addComponent(jButtonNewGame)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 82, Short.MAX_VALUE)
                .addComponent(jButtonQuit)
                .addGap(71, 71, 71))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(111, 111, 111))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(P2Wins)
                        .addGroup(layout.createSequentialGroup()
                            .addGap(135, 135, 135)
                            .addComponent(P1Wins)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(165, 165, 165)
                        .addComponent(Tietxt)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonNewGame)
                    .addComponent(jButtonQuit))
                .addGap(36, 36, 36)
                .addComponent(P1Wins)
                .addGap(29, 29, 29)
                .addComponent(P2Wins)
                .addGap(26, 26, 26)
                .addComponent(Tietxt)
                .addContainerGap(116, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButtonQuitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonQuitActionPerformed
        System.exit(0);
    }//GEN-LAST:event_jButtonQuitActionPerformed

    private void jButtonNewGameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonNewGameActionPerformed
        setVisible(false);
        board1.initGame();
    }//GEN-LAST:event_jButtonNewGameActionPerformed
    
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                GameOverDialog dialog = new GameOverDialog(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }
    
    public void winner(int i) {
        if (i == 1) {
            P1Wins.setVisible(true);
        }
        if (i == 2) {
            P2Wins.setVisible(true);
        }
        if (i == 3) {
            Tietxt.setVisible(true);
        }
        
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel P1Wins;
    private javax.swing.JLabel P2Wins;
    private javax.swing.JLabel Tietxt;
    private javax.swing.JButton jButtonNewGame;
    private javax.swing.JButton jButtonQuit;
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables

    private com.mycompany.snake.Board board1;
    
}
