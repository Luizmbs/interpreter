package org.example;

public class Library {

    public static String formula = "diasAtraso * valorDiario + 1";

    public static double calcularMulta(double diasAtraso, double valorDiario) {
        String expressao;
        expressao = formula.replace("diasAtraso", Double.toString(diasAtraso));
        expressao = expressao.replace("valorDiario", Double.toString(valorDiario));
        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas(expressao);
        return interpretador.interpretar();
    }
}
