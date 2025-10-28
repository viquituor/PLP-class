package br.edu.ifba.tipagem_sintaxe;

public class App {

    private static final float DIVISOR = 10;

    // TIPAGEM EM JAVA: FORTE, ESTÁTICA e EXPLÍCITA
    private static int somar(int a, int b) {
        int resultado = a + b;

        return resultado;
    }

    private static float dividir(int a) {
        float resultado = a / DIVISOR;

        return resultado;
    }

    private static record Resultado(int soma, float divisao) {}

    private static Resultado somarDividir(int a, int b) {
        int soma = somar(a, b);
        float divisao = dividir(a);

        return new Resultado(soma, divisao);
    }

    public static void main(String[] args) throws Exception {
        int soma = somar(5, 4);
        System.out.println("resultado da soma: " + soma);

        float divisao = dividir(23);
        System.out.println("resultado da divisão: " + divisao);

        Resultado resultado = somarDividir(5, 4);
        System.out.println("resultados (soma, divisão): " + resultado.soma + ", " + resultado.divisao);
    }
}
