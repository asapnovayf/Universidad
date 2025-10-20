
package arreglos;
  
import java.util.Random;
import java.util.Scanner;
public class TallerClaseNo4 {


   public static void main(String[] args) {
       try (Scanner leer = new Scanner(System.in)) {
           Random random = new Random();
           System.out.print("Ingrese el tamaño del arreglo: ");
           int tamaño = leer.nextInt();
           int []numeros = new int[tamaño];
           int pares = 0;

           for (int i = 0; i < tamaño; i++) {
               numeros[i] = random.nextInt(100) + 1;
               if (numeros[i] % 2 == 0) {
                   pares++;
               }
           }

           int impares = tamaño - pares;
           int ceros = tamaño - pares - impares;

           System.out.println("Elementos del arreglo:");
           for (int i = 0; i < tamaño; i++) {
               System.out.print(numeros[i] + " ");
           }

           System.out.println(" Cantidad de números pares: " + pares);
           System.out.println(" Cantidad de números impares: " + impares);
           System.out.println(" Cantidad de ceros: " + ceros);

       }
   }
}