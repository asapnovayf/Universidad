
package arreglos;


public class Arreglos2 {

    public static void main(String[] args) {
        //1. Declaracion de arreglo
        int numeros[] = new int[6];
        //2. Llenado de arreglos
        numeros[0]=5;
        numeros[1]=10;
        numeros[2]=3;
        numeros[3]=4;
        numeros[4]=6;
        numeros[5]=9;
        //3. Impresiones de arreglos con for classic
        for (int i = 0; i < 6; i++) {
            System.out.println(numeros[i]);
        }
        System.out.println("*********************************************");
        //4. Impresion de For variacion
        for (int e : numeros) {
            System.out.println(e);
        }
    }
    
}
