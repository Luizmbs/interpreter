package org.example;

public class Loan {
    private double diasAtraso;
    private double valorDiario;

    public double getDiasAtraso() {
        return diasAtraso;
    }

    public void setDiasAtraso(double diasAtraso) {
        this.diasAtraso = diasAtraso;
    }

    public double getValorDiario() {
        return valorDiario;
    }

    public void setValorDiario(double valorDiario) {
        this.valorDiario = valorDiario;
    }

    public double calcularMulta() {
        return Library.calcularMulta(this.diasAtraso, this.valorDiario);
    }
}
