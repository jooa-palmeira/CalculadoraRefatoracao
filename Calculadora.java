/**
 * Classe Calculadora - realiza operações matemáticas básicas.
 * Esta classe simula o núcleo de cálculos de um sistema financeiro.
 * 
 * @author João Victor Palmeira
 * @version 1.0
 */
public class Calculadora {

    /**
     * Armazena o resultado da última operação executada.
     */
    public int r = 0;

    /**
     * Realiza a soma entre dois números inteiros.
     *
     * @param a primeiro valor
     * @param b segundo valor
     * @return resultado da soma
     */
    public int somar(int a, int b) {
        return a + b;
    }

    /**
     * Realiza a subtração entre dois números inteiros.
     *
     * @param a primeiro valor
     * @param b segundo valor
     * @return resultado da subtração
     */
    public int subtrair(int a, int b) {
        return a - b;
    }

    /**
     * Realiza a multiplicação entre dois números inteiros.
     *
     * @param a primeiro valor
     * @param b segundo valor
     * @return resultado da multiplicação
     */
    public int multiplicar(int a, int b) {
        return a * b;
    }

    /**
     * Realiza a divisão entre dois números inteiros.
     *
     * @param a primeiro valor
     * @param b segundo valor
     * @return resultado da divisão
     * @throws IllegalArgumentException se b for igual a zero
     */
    public int dividir(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Divisao por zero não é permitida.");
        }
        return a / b;
    }

    /**
     * Método principal que identifica a operação desejada
     * e direciona para o método correto.
     *
     * @param a  primeiro valor
     * @param b  segundo valor
     * @param op operador (+, -, *, /)
     * @return resultado final
     * @throws IllegalArgumentException se o operador informado for inválido
     */
    public int calc(int a, int b, String op) {

        switch (op) {
            case "+":
                r = somar(a, b);
                break;
            case "-":
                r = subtrair(a, b);
                break;
            case "*":
                r = multiplicar(a, b);
                break;
            case "/":
                r = dividir(a, b);
                break;
            default:
                throw new IllegalArgumentException("Operador invalido: " + op);
        }

        return r;
    }
}
