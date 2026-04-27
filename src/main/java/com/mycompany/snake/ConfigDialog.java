/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package com.mycompany.snake;

import java.awt.GridLayout;

/**
 *
 * @author sergarmed3
 */
  

    public class ConfigDialog extends javax.swing.JDialog {

        private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ConfigDialog.class.getName());

        public String nombreUsuario;
        public String nombreUsuario1;
        public int delay;
        public boolean confirmado = false;
        public boolean multiplayer = false;

        public ConfigDialog(java.awt.Frame parent) {
            super(parent, "Configuración de Snake", true);
            setLayout(new GridLayout(4, 2, 10, 10));
            initComponents();
            setLocationRelativeTo(null);
            P2txtName.setVisible(false);
            txtName2.setVisible(false);
        }

        @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtName = new javax.swing.JTextField();
        comboLevel = new javax.swing.JComboBox<>();
        btnJugar = new javax.swing.JButton();
        P2txtName = new javax.swing.JLabel();
        txtName2 = new javax.swing.JTextField();
        playersNumber = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setText("Name");

        jLabel2.setText("Mode");

        txtName.addActionListener(this::txtNameActionPerformed);

        comboLevel.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Easy", "Medium ", "Hard" }));

        btnJugar.setText("Play");
        btnJugar.addActionListener(this::btnJugarActionPerformed);

        P2txtName.setText("Name P2");

        txtName2.addActionListener(this::txtName2ActionPerformed);

        playersNumber.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1", "2" }));
        playersNumber.addActionListener(this::playersNumberActionPerformed);

        jLabel3.setText("Players");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(155, 155, 155)
                .addComponent(btnJugar)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(71, 71, 71)
                        .addComponent(P2txtName)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtName2))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(74, 74, 74)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel1)
                                    .addComponent(jLabel2))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 25, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel3)
                                .addGap(18, 18, 18)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(comboLevel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(playersNumber, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(74, 74, 74))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(62, 62, 62)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtName2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(P2txtName))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 87, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(playersNumber, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(68, 68, 68)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(comboLevel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(35, 35, 35)
                .addComponent(btnJugar)
                .addGap(47, 47, 47))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNameActionPerformed

    }//GEN-LAST:event_txtNameActionPerformed

    private void btnJugarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnJugarActionPerformed

        int players = (int) playersNumber.getSelectedIndex() + 1;
        System.out.println(players);

        if (players == 2) {
            multiplayer = true;
        }
        this.nombreUsuario = txtName.getText();
        if (multiplayer) {
            this.nombreUsuario1 = txtName2.getText();
        }
        String nivel = (String) comboLevel.getSelectedItem();

        if (nivel.equals("Easy")) {
            this.delay = 200;
        } else if (nivel.equals("Medium")) {
            this.delay = 120;
        } else {
            this.delay = 70;
        }

        this.confirmado = true;
        this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_btnJugarActionPerformed

    private void txtName2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtName2ActionPerformed
       
    }//GEN-LAST:event_txtName2ActionPerformed

    private void playersNumberActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_playersNumberActionPerformed
        int players = playersNumber.getSelectedIndex();
        if (playersNumber.getSelectedIndex() == 1) {
            multiplayer = true;
            txtName2.setVisible(true);
            P2txtName.setVisible(true);

        
         }    }//GEN-LAST:event_playersNumberActionPerformed

    public boolean isConfirmado() {
        return confirmado;
    }

    public String getNombre() {
        return nombreUsuario;
    }
    

    public int getDelay() {
        return delay;
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel P2txtName;
    private javax.swing.JButton btnJugar;
    private javax.swing.JComboBox<String> comboLevel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JComboBox<String> playersNumber;
    private javax.swing.JTextField txtName;
    private javax.swing.JTextField txtName2;
    // End of variables declaration//GEN-END:variables
}
