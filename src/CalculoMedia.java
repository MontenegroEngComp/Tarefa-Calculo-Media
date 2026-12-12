import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class CalculoMedia {

    private static final int QUANTIDADE_DE_NOTAS = 4;
    private static final double NOTA_MINIMA = 0.0;
    private static final double NOTA_MAXIMA = 10.0;
    private static final String FORMATO_NUMERO = "[+-]?\\d*\\.?\\d+";
    private static final Locale PORTUGUES_BRASIL = Locale.forLanguageTag("pt-BR");

    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            double[] notas = new double[QUANTIDADE_DE_NOTAS];

            for (int i = 0; i < notas.length; i++) {
                notas[i] = lerNota(entrada, i + 1);
            }

            System.out.printf(PORTUGUES_BRASIL, "Média aritmética: %.2f%n", calcularMedia(notas));
        } catch (NoSuchElementException e) {
            System.out.println();
            System.out.println("A entrada foi encerrada antes das quatro notas. Nenhuma média foi calculada.");
        }
    }

    // Repete a pergunta até receber um número entre 0 e 10. Aceita vírgula ou ponto como separador decimal.
    // Remove o BOM que o PowerShell acrescenta ao início da entrada redirecionada.
    static double lerNota(Scanner entrada, int posicao) {
        while (true) {
            System.out.print("Digite a " + posicao + "ª nota (0 a 10): ");
            String texto = entrada.nextLine().replace("\uFEFF", "").trim().replace(',', '.');

            // O parseDouble também aceita textos como "7d" e "0x1p3", que não são notas.
            if (!texto.matches(FORMATO_NUMERO)) {
                System.out.println("Valor inválido. Digite um número, como 7 ou 8,5.");
                continue;
            }

            double nota = Double.parseDouble(texto);
            if (nota >= NOTA_MINIMA && nota <= NOTA_MAXIMA) {
                return nota;
            }
            System.out.println("A nota deve estar entre 0 e 10.");
        }
    }

    static double calcularMedia(double[] notas) {
        double soma = 0;
        for (double nota : notas) {
            soma += nota;
        }
        return soma / notas.length;
    }
}
