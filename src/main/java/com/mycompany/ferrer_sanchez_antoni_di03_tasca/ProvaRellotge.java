package com.mycompany.ferrer_sanchez_antoni_di03_tasca;

import java.awt.*;
import javax.swing.*;
/**
 *
 * @author toniferrer
 */

public class ProvaRellotge extends javax.swing.JFrame {
    private final RellotgeDigital rellotge = new RellotgeDigital();
    private final JCheckBox format24h = new JCheckBox("24h", true);
    private final JCheckBox alarmaActiva = new JCheckBox("Alarma");
    private final JSpinner hora = new JSpinner(new SpinnerNumberModel(0, 0, 23, 1));
    private final JSpinner minut = new JSpinner(new SpinnerNumberModel(0, 0, 59, 1));
    private final JTextField missatge = new JTextField("Es l'hora");
    private final JButton guardar = new JButton("Guardar configuració");

    public ProvaRellotge(){
        setTitle("Rellotge amb alarma");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(rellotge, BorderLayout.CENTER);

        JPanel panell = new JPanel(new GridLayout(0, 1));

        panell.add(format24h);
        panell.add(alarmaActiva);

        panell.add(new JLabel("Hora:"));
        panell.add(hora);

        panell.add(new JLabel("Minut:"));
        panell.add(minut);

        panell.add(new JLabel("Nom de l'Alarma:"));
        panell.add(missatge);

        JPanel configuracio = new JPanel(new BorderLayout());
        configuracio.add(panell, BorderLayout.CENTER);
        configuracio.add(guardar, BorderLayout.SOUTH);

        add(configuracio, BorderLayout.SOUTH);

        format24h.addActionListener(e -> rellotge.setFormat24h(format24h.isSelected()));
        guardar.addActionListener(e -> guardarConfiguracio());

        rellotge.addAlarmListener(e -> JOptionPane.showMessageDialog(this, e.getMissatge()));

        pack();
        setLocationRelativeTo(null);
    }

    private void guardarConfiguracio(){
        rellotge.setHoraAlarma((int) hora.getValue());
        rellotge.setMinutAlarma((int) minut.getValue());
        rellotge.setMissatgeAlarma(missatge.getText());
        rellotge.setAlarmaActiva(alarmaActiva.isSelected());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new ProvaRellotge().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
