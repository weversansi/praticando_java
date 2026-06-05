import java.util.Random;
import java.util.Scanner;

public class JogoDeAdivinhacao {
    public static void main(String[] args) {

        int numeroSorteado = new Random().nextInt(100);
        Scanner leitura = new Scanner(System.in);
        int tentativas = 0;
        int escolha = 0;

        System.out.println(numeroSorteado);
        while (tentativas < 5){

            System.out.println("Escolha um número para tentar a sorte: ");
            escolha = leitura.nextInt();

            if (escolha == numeroSorteado){
                System.out.println(String.format("Parabéns, você acertou o número sorteado %d", numeroSorteado));
                break;

            }else{
            System.out.println("Que pena, você não acertou. Tente novamente!");
            tentativas++;

            }

            if (tentativas == 5){
                System.out.println("Que pena, você atingiu o limite de tentativas! ");
                break;
            }
        }



    }
}
