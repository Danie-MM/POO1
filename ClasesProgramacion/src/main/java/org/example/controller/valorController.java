package org.example.controller;

import org.example.model.valor;

public class valorController {
    private valor modelo;

    public valorController(valor modelo) {
        this.modelo = modelo;
    }

    public void setValores(double a, double b, double c) {
        modelo.setV1(a);
        modelo.setV2(b);
        modelo.setV3(c);
    }

    public double obtenerSuma() {
        return modelo.suma();
    }

    public double obtenerPromedio() {
        return modelo.promedio();
    }

    public double obtenerMenor() {
        return modelo.menor();
    }

    public void depositar(double monto) {
        modelo.depositar(monto);
    }

    public boolean retirar(double monto) {
        return modelo.retirar(monto);
    }

    public double getSaldo() {
        return modelo.getSaldo();
    }
}


