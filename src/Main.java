import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Critério de parada:");
        System.out.println("(1) Quando não houver mais erro em uma época");
        System.out.println("(2) Número máximo de épocas");
        System.out.print("Opção: ");

        int opcaoParada = scanner.nextInt();
        boolean usarMaxEpocas = opcaoParada == 2;
        int qtdEpocas = 0;

        if (usarMaxEpocas) {
            System.out.print("Informe o número máximo de épocas: ");
            qtdEpocas = scanner.nextInt();
        }

        PerceptronJogadorPiloto.treinar(usarMaxEpocas, qtdEpocas);

        scanner.nextLine();

        System.out.println("\nAgora vamos testar (digite 'sair' para finalizar)");
        System.out.println("Dica: nome e 3 valores 0/1, exemplo: joao 1 0 1");

        while (true) {
            System.out.print("Entrada: ");
            String linha = scanner.nextLine().trim();

            if (linha.equalsIgnoreCase("sair")) {
                break;
            }

            String[] partes = linha.split("\\s+");
            if (partes.length != 4) {
                System.out.println("Formato inválido. Use: nome 0/1 0/1 0/1");
                continue;
            }

            String nome = partes[0];
            int[] entrada = new int[3];
            boolean invalido = false;

            for (int i = 0; i < 3; i++) {
                if (!partes[i + 1].equals("0") && !partes[i + 1].equals("1")) {
                    invalido = true;
                    break;
                }

                entrada[i] = Integer.parseInt(partes[i + 1]);
            }

            if (invalido) {
                System.out.println("Valores inválidos. Use apenas 0 ou 1.");
                continue;
            }

            PerceptronJogadorPiloto.testar(nome, entrada);
        }
    }
}