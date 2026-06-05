import java.util.Scanner;

public class OutroLoop {
    public static void main(String[] args) {

        Scanner leitura = new Scanner(System.in); //Usando uma api para leitura
        double mediaAvaliacao = 0;
        double nota = 0;
        int totalNotas = 0;

        while (nota != -1) {
            System.out.println("Qual será sua avaliação ou -1 para encerar: ");
            nota = leitura.nextDouble();

            if (nota != -1) {
                mediaAvaliacao += nota;
                totalNotas++;
            }

        }
        System.out.println("Média das avalicações dos filmes: "+mediaAvaliacao/totalNotas);
    }
}
