import java.util.Scanner;

public class CalculadoraArea {
    public static void main(String[] args) {

        Scanner leitura = new Scanner(System.in);
        double resultado = 0;

        System.out.println("Digite uma opção 1 - Área do Quadrado / 2 - Área do Círculo: ");
        int escolha = leitura.nextInt();

        if ( escolha == 1 ) {
            System.out.println("Opção escolhida: Área do Quadrado\nDigite o lado do quadrado: ");
            double lado = leitura.nextDouble();
            resultado = Math.pow(lado, 2); // Calculando expoente

        }else if ( escolha == 2 ){
            System.out.println("Opção escolhida: Área do Circulo\nDigite o raio: ");
            double raio = leitura.nextDouble();
            resultado = 3.14*(Math.pow(raio, 2));

        }else{
            System.out.println("Opção inválida");
        }

        if ( resultado != 0 ){
            System.out.println(String.format("Resultado: %.2f m²",resultado));
        }

    }
}
