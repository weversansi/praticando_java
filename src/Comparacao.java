import java.util.Scanner;

public class Comparacao {
    public static void main(String[] args) {

        Scanner lerNumero = new Scanner(System.in);

        System.out.println("Digite o primeiro número: ");
        int numeroUm = lerNumero.nextInt();
        System.out.println("Digite o segundo número: ");
        int numeroDois = lerNumero.nextInt();
        
        if (numeroUm == numeroDois){
            System.out.println(String.format("%d são iguais %d", numeroUm, numeroDois));
        } else if (numeroUm > numeroDois) {
            System.out.println(String.format("%d é maior que %d", numeroUm, numeroDois));
        }else {
            System.out.println(String.format("%d é maior que %d", numeroDois, numeroUm));
        }


    }
}
