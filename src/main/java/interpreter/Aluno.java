
package padroescomportamentais.interpreter;

public class Aluno {

    private double nota1;
    private double nota2;
    private double notaRecuperacao;

    public double getNota1() {
        return nota1;
    }

    public void setNota1(double nota1) {
        this.nota1 = nota1;
    }

    public double getNota2() {
        return nota2;
    }

    public void setNota2(double nota2) {
        this.nota2 = nota2;
    }

    public double getNotaRecuperacao() {
        return notaRecuperacao;
    }

    public void setNotaRecuperacao(double notaRecuperacao) {
        this.notaRecuperacao = notaRecuperacao;
    }

    public double calcularNota() {
        return Escola.calcularNota(this.nota1, this.nota2);
    }

    public double calcularMediaPonderada() {
        return Escola.calcularMediaPonderada(
                this.nota1, this.nota2);
    }

    public double calcularPercentual() {
        return Escola.calcularPercentual(this.calcularNota());
    }

    public double calcularMediaRecuperacao() {
        return Escola.calcularMediaRecuperacao(
                this.calcularNota(), this.notaRecuperacao);
    }
}
