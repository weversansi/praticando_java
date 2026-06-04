import java.util.Scanner;

public class LeituraDeDados {
    public static void main(String[] args) {

        Scanner leitura = new Scanner(System.in); //Usando uma api para leitura

        System.out.println("Digite seu filme favorito: ");
        String filme = leitura.nextLine();
        System.out.println("Digite o ano de lançamento: ");
        int anoDeLancamento = leitura.nextInt();
        System.out.println("Qual será sua avaliação 0 a 10: ");
        double avaliacao = leitura.nextDouble();

        System.out.println(filme);
        System.out.println(anoDeLancamento);
        System.out.println(avaliacao);

    }
}
