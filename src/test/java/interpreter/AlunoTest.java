package padroescomportamentais.interpreter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AlunoTest {

    @Test
    void deveCalcularExpressaoComFormula() {
        Aluno aluno = new Aluno();
        aluno.setNota1(2.0);
        aluno.setNota2(5.0);

        assertEquals(9.0, aluno.calcularNota());
    }


    @Test
    void deveCalcularMediaPonderada() {
        Aluno aluno = new Aluno();
        aluno.setNota1(6.0);
        aluno.setNota2(8.0);

        assertEquals(7.2, aluno.calcularMediaPonderada());
    }

    @Test
    void deveCalcularPercentualDeAproveitamento() {
        Aluno aluno = new Aluno();
        aluno.setNota1(2.0);
        aluno.setNota2(5.0);

        assertEquals(90.0, aluno.calcularPercentual());
    }

    @Test
    void deveCalcularMediaComRecuperacao() {
        Aluno aluno = new Aluno();
        aluno.setNota1(2.0);
        aluno.setNota2(5.0);
        aluno.setNotaRecuperacao(8.0);

        assertEquals(8.5, aluno.calcularMediaRecuperacao());
    }

}