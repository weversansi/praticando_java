import java.util.Scanner;

public class Loop {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in); //Usando uma api para leitura
        double mediaAvaliacao = 0;
        double nota = 0;

        for (int i =0; i < 3; i++) {
            System.out.println("Qual será sua avaliação 0 a 10: ");
            nota = leitura.nextDouble();
            mediaAvaliacao += nota;
        }
        System.out.println("Média das avalicações dos filmes: "+mediaAvaliacao/3);
    }
}
