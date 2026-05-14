public class tipoDados {
    public  static void  main(String [] args) {

        System.out.println("Tipos de dados | Primitivos:");
        System.out.println("Tipos de dados | Primitivos:");

        // 8 bits, intervalo de -128 a 127
        byte oitoBits = 100;

        // 16 bits, intervalo de -32,768 a 32,767
        short numeroPequeno = 3200;

        // 32 bits, intervalo de -2~31-1 a 2~31-1
        int numeroInteiro = 320000;

        // 32 bits, intervalo de -2~63-1 a 2~63-1
        long numeroLongo = 320000000;

        // 32 bits, ponto flutuante de precisão dupla
        float numeroFlutuante = 32;

        // 64 bits, ponto flutuante de precisão dupla
        double decimalPreciso = 32.6;

        // 12 bits, caracteres
        char caracter = 'a';

        // true ou false
        boolean teste = true;


        System.out.println("Valor byte: " + oitoBits);
        System.out.println("Valor short: " + numeroPequeno);
        System.out.println("Valor int: " + numeroInteiro);
        System.out.println("Valor long: " + numeroLongo);
        System.out.println("Valor flutuante: " + numeroFlutuante);
        System.out.println("Valor decimal: " + decimalPreciso);
        System.out.println("Valor caracter: " + caracter);
        System.out.println("Valor bool: " + teste);
    }
}
