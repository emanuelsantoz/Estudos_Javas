public class Matrizes {
    public static void main(String[] args){
        // Matrizes
        int [][] matriz ={
                {1, 43, 5},
                {2, 0, 324},
                {6, 34, 235}
        };

        int [][] matrizTamFixo = new int [2][2];

        //Mostrar a matriz na tela
        System.out.println("\n Mostrar valores da matriz: ");

        for(int i=0; i < matriz.length; i++){
            for(int j =0; j< matriz[i].length; j++){
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println(" ");
        }
    }
}