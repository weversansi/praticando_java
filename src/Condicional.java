public class Condicional {
    public static void main(String[] args) {

        int anoDeLacamento = 1990;
        boolean incluidoNoPlano = true;
        double notaDoFilme = 8.1;
        String tipoPlano = "plus";


        if (anoDeLacamento >= 2022){
            System.out.println("Lançamento que os clientes estão curtindo");
        }else{
            System.out.println("Filme retrô que vale a pena assistir");
        }

        if (incluidoNoPlano == true && tipoPlano.equalsIgnoreCase("plus")){
            System.out.println("Acesso liberado!");
        }else{
            System.out.println("Acesso Negado! Deve-se pagar a locação");
        }
    }
}
