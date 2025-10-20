public class Ejercicio2 {
   public static void main(String[] args) {
       int[] multiplos = new int[10];
       int numero = 1;
       int contador = 0;
       // Llenar el arreglo con los primeros 10 múltiplos de 3 y 5
       while (contador < multiplos.length) {
           if (numero % 3 == 0 || numero % 5 == 0) {
               multiplos[contador] = numero;
               contador++;
           }
           numero++;
       }
       System.out.println("Múltiplos de 3 o 5:");
       for (int m : multiplos) {
           System.out.print(m + " ");
       }
   }
}