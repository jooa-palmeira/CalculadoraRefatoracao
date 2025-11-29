/**
 * Classe de teste para a Calculadora.
 * Executa chamadas de teste e exibe os resultados.
 */

public class TesteCalculadora {
    public static void main(String[] args) {
        Calculadora calc = new Calculadora();

        try {
            System.out.println("2 + 3 = " + calc.calc(2, 3, "+"));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            System.out.println("10 - 4 = " + calc.calc(10, 4, "-"));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            System.out.println("5 * 3 = " + calc.calc(5, 3, "*"));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            System.out.println("8 / 2 = " + calc.calc(8, 2, "/"));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            System.out.println("5 / 0 = " + calc.calc(5, 0, "/"));
        } catch (IllegalArgumentException e) {
            System.out.println("Erro esperado (divisao por zero): " + e.getMessage());
        }

        try {
            System.out.println("5 x 5 = " + calc.calc(5, 5, "x"));
        } catch (IllegalArgumentException e) {
            System.out.println("Erro esperado (operador inválido): " + e.getMessage());
        }
    }
}
