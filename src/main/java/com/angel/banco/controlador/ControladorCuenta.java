/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.angel.banco.controlador;

import com.angel.banco.modelo.Cuenta;

public class ControladorCuenta {

    private final Cuenta cuenta;

    public ControladorCuenta(Cuenta cuenta) {
        this.cuenta = cuenta;
    }

    public void consignar(double monto) {
        cuenta.consignar(monto);
    }

    public void retirar(double monto) {
        cuenta.retirar(monto);
    }

    public double verSaldo() {
        return cuenta.getSaldo();
    }

    public String mostrarDatos() {
        return cuenta.mostrarDatos();
    }
}