import java.util.Scanner;

public class CalculoMedia {

    private static final int QUANTIDADE_DE_NOTAS = 4;

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double soma = 0;

        for (int posicao = 1; posicao <= QUANTIDADE_DE_NOTAS; posicao++) {
            System.out.print("Digite a " + posicao + "ª nota: ");
            soma += entrada.nextDouble();
        }

        double media = soma / QUANTIDADE_DE_NOTAS;
        System.out.printf("Média aritmética: %.2f%n", media);
        entrada.close();
    }
}
