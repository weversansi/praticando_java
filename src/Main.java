public class Main {
     public static void main(String[] args){
         System.out.println("Esse é o Scream Match");
         System.out.println("Filme: Top Gun: Maverick");

         int anoDeLacamento = 2022;
         System.out.println("Ano de lançamento: " + anoDeLacamento);
         boolean incluidoNoPlano = true;
         double notaDoFilme = 8.1;
         // Média calculada pela nota 3 notas de João, Weverton e Emilly Giovana

         double media = (9.8 + 6.3 + 8)/3;
         System.out.println(media);
         String sinopse = """
                 Filme Top Gun 
                 Filme de aventura com galhã dos anos 80
                 Muio bom!
                 Ano de lançamento: %s
                 """.formatted(anoDeLacamento);

         System.out.println(sinopse);
         int classificacao = (int) (media/2);

         System.out.println(classificacao);

     }
}
