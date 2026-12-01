package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LoanTest {

    @Test
    void deveCalcularExpressaoComFormula() {
        Loan emprestimo = new Loan();
        emprestimo.setDiasAtraso(3.0);
        emprestimo.setValorDiario(2.0);

        assertEquals(7.0, emprestimo.calcularMulta());
    }

}
