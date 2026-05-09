public class PerceptronJogadorPiloto {
    static double taxaAprendizado = 1.0;

    static double[] weights = {0, 0, 0};

    static int[][] entradas = {
            {1, 0, 0}, // Neymar
            {1, 0, 1}, // Messi
            {1, 1, 0}, // Barichello
            {1, 1, 1}  // Massa
    };

    static int[] saidasEsperadas = {
            0,
            0,
            1,
            1
    };

    // Nomes dos atletas na mesma ordem das entradas
    static String[] atletas = {
            "Neymar",
            "Messi",
            "Barrichello",
            "Massa"
    };

    public static double calcularSoma(int[] entrada) {
        double soma = 0;

        for (int i = 0; i < weights.length; i++) {
            soma += entrada[i] * weights[i];
        }

        return soma;
    }

    public static int ativacao(double soma) {
        if (soma > 0) {
            return 1;
        }

        return 0;
    }

    private static void imprimirPesos() {
        System.out.println(
                "w1 = " + weights[0]
                        + " | w2 = " + weights[1]
                        + " | w3 = " + weights[2]
        );
    }

    public static void treinar(boolean usarMaxEpocas, int maxEpocas) {
        boolean erro;
        int epoca = 0;

        do {
            erro = false;

            System.out.println("\nÉPOCA " + epoca);

            for (int i = 0; i < entradas.length; i++) {
                int[] entrada = entradas[i];
                String atleta = atletas[i];

                double soma = calcularSoma(entrada);
                int saida = ativacao(soma);
                int erroAtual = saidasEsperadas[i] - saida;

                System.out.println("Atleta: " + atleta);
                System.out.println("Entrada: "
                        + entrada[0] + " "
                        + entrada[1] + " "
                        + entrada[2]);
                System.out.println("Função soma: " + soma);
                System.out.println("Saída gerada: " + saida);
                System.out.println("Saída esperada: " + saidasEsperadas[i]);
                System.out.println("Erro: " + erroAtual);

                if (erroAtual != 0) {
                    erro = true;

                    System.out.println("Pesos antes do ajuste:");
                    imprimirPesos();

                    for (int j = 0; j < weights.length; j++) {
                        weights[j] = weights[j]
                                + taxaAprendizado
                                * erroAtual
                                * entrada[j];
                    }

                    System.out.println("Pesos ajustados:");
                    imprimirPesos();
                } else {
                    System.out.println("Pesos mantidos:");
                    imprimirPesos();
                }

                System.out.println("---------------------------");
            }

            epoca++;

        } while ((!usarMaxEpocas && erro) || (usarMaxEpocas && epoca < maxEpocas));

        System.out.println("\nTREINAMENTO FINALIZADO!");
    }

    // Teste
    public static void testar(String atleta, int[] entrada) {
        double soma = calcularSoma(entrada);
        int saida = ativacao(soma);

        System.out.println("\nTeste:");
        System.out.println("Atleta: " + atleta);
        System.out.println(
                entrada[0] + " "
                        + entrada[1] + " "
                        + entrada[2]
        );

        if (saida == 0) {
            System.out.println("Classe: Jogador");
        } else {
            System.out.println("Classe: Piloto");
        }
    }
}
