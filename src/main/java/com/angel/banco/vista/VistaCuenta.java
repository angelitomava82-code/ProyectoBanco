/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.angel.banco.vista;

import javax.swing.*;
import com.angel.banco.controlador.ControladorCuenta;

public class VistaCuenta extends JFrame {


    public VistaCuenta(ControladorCuenta controlador) {

        setTitle("Banco");
        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JButton btnSaldo = new JButton("Ver Saldo");

        btnSaldo.addActionListener(e -> {
            double saldo = controlador.verSaldo();
            JOptionPane.showMessageDialog(null, "Saldo: " + saldo);
        });

        add(btnSaldo);
        setVisible(true);
    }
}