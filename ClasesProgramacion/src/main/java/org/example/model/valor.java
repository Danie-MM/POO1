package org.example.model;

public class valor {
    private double v1;
    private double v2;
    private double v3;
    private double saldo;

    public valor() {
    }

    public valor(double v1, double v2, double v3, double saldo) {
        this.v1 = v1;
        this.v2 = v2;
        this.v3 = v3;
        this.saldo = saldo;
    }

    public double getV1() {
        return v1;
    }

    public void setV1(double v1) {
        this.v1 = v1;
    }

    public double getV2() {
        return v2;
    }

    public void setV2(double v2) {
        this.v2 = v2;
    }

    public double getV3() {
        return v3;
    }

    public void setV3(double v3) {
        this.v3 = v3;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double suma() {
        return v1 + v2 + v3;
    }

    public double promedio() {
        return suma() / 3;
    }

    public double menor() {
        return Math.min(v1, Math.min(v2, v3));
    }

    public void depositar(double monto) {
        saldo += monto;
    }

    public boolean retirar(double monto) {
        if (monto <= saldo) {
            saldo -= monto;
            return true;
        }
        return false;
    }
}
