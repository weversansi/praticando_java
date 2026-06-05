import java.util.Scanner;

public class Tabuada {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        System.out.println("Escolha um número para ser feito a tabuada até 10: ");
        int numero = leitura.nextInt();
        double conta = 0;

        for ( int i = 1; i < 11; i++ ){
            conta = i*numero;
            System.out.println(String.format("%d x %d = %.0f",numero, i, conta));
        }
    }
}
