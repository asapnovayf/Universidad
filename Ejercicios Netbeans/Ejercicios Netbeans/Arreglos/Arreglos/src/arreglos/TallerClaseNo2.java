
package arreglos;

   public class TallerClaseNo2 {

       public static void main(String[] args) {
       int[] multiplos = new int[8];
       int valor = 0;
       for (int i = 0; i < multiplos.length; i++) {
           valor += 15; // múltiplo de 3 y 5 (mínimo común múltiplo)
           multiplos[i] = valor;
       }
       System.out.println("Arreglo con múltiplos de 3 y 5:");
       for (int i = 0; i < multiplos.length; i++) {
           System.out.print(" "+multiplos[i]+" ");
       }
   }
}
