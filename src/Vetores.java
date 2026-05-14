public class Vetores {
    public static void main(String[] args){
        // --> Instanciando na memoria duas variaveis e inicializando com valores
        int[] numbers = { 1,2,3,4,5,6};
        String[] names = {"João Pedro", "Fernando Oliveria", "Marcos Paulo"};


        // --> Instanciando na memoria duas variaveis e seus respectivos tamanhos
        int[] numeros = new int[5];
        String[] nomes = new String[5]; // --> Inicializando variaveis e passando o tamanho total

        // mostrar
        System.out.println("Vetor de números: "+ numbers);

        // percorrer
        System.out.println("Valores do vetor usando FOR");
        for(int i =0; i< numbers.length; i++){
            System.out.println("Elementos na posição ["+ i + "]:" + numbers[i]);
        }

    }
}
