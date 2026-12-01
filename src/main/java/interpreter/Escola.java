
package padroescomportamentais.interpreter;

public class Escola {

    public static String formula = "nota1 2 * nota2 +";

    public static String formulaMediaPonderada =
            "nota1 2 * nota2 3 * + 5 /";

    public static String formulaPercentual =
            "nota 100 * 10 /";

    public static String formulaRecuperacao =
            "nota1 notaRecuperacao + 2 /";

    public static double calcularNota(double nota1, double nota2) {
        String expressao = formula.replace(
                "nota1", Double.toString(nota1));

        expressao = expressao.replace(
                "nota2", Double.toString(nota2));

        return interpretar(expressao);
    }

    public static double calcularMediaPonderada(
            double nota1, double nota2) {

        String expressao = formulaMediaPonderada.replace(
                "nota1", Double.toString(nota1));

        expressao = expressao.replace(
                "nota2", Double.toString(nota2));

        return interpretar(expressao);
    }

    public static double calcularPercentual(double nota) {
        String expressao = formulaPercentual.replace(
                "nota", Double.toString(nota));

        return interpretar(expressao);
    }

    public static double calcularMediaRecuperacao(
            double nota1, double notaRecuperacao) {

        String expressao = formulaRecuperacao.replace(
                "nota1", Double.toString(nota1));

        expressao = expressao.replace(
                "notaRecuperacao",
                Double.toString(notaRecuperacao));

        return interpretar(expressao);
    }

    private static double interpretar(String expressao) {
        InterpretadorExpressao interpretador =
                new InterpretadorExpressoesAritmeticas(expressao);

        return interpretador.interpretar();
    }
}
