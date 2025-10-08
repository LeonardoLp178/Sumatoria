import java.util.Arrays;

public class App {
    public static void main(String[] args) throws Exception {

        //declaracion
        int[][] arBia;

        //inicializacion
        arBia=new int[4][4];
        int[][] arBib=new int[4][4];

        //declaracion literal
        int[][]arBic={
            {1,2,3,4},
            {1,2,3,4},
            {1,2,3,4},
            {1,2,3,4}
        };
        //acceso
        System.out.println(arBia[1][1]);
        System.out.println(arBic[0][3]);
        //modificacion
        arBic[0][0]=4;
        //recorrido
        for (int[] fila:arBic){
            for(int valor: fila){
                System.out.print(valor);
            }
            System.out.println();
        }
        System.out.println(arBic.length);
        System.out.println("---------------------------");
        //recorrido usando for normal
        for(int i = 0; i < arBic.length; i++){
            for(int j = 0; i <arBic.length; i++){
                System.out.print(arBic[i][j]);
            }
            System.out.println();
        }
        //areglo irregular
        int [][] arBijagged={
            {1,2},
            {1,2,3,4},
            {1,2,3},
            {1,2,3}
        };
        System.out.println(Arrays.toString(arBijagged[0]));

        for(int i = 0; i < arBijagged.length; i++){
            for(int j = 0; i < arBijagged[i].length; i++){
                System.out.print(arBijagged[i][j]);
            }
            System.out.println();
        }
        System.out.println("***************************");
            for (int[] fila:arBijagged){
            for(int valor: fila){
                System.out.print(valor);
            }
            System.out.println();
        }
    }
}