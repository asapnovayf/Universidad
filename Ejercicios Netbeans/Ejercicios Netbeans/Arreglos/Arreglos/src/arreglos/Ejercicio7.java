
package arreglos;

public class Ejercicio7 {

    @SuppressWarnings("empty-statement")
    public static void main(String[] args) {
        // 1 Declaracion
        double matriz[][]= new double[3][3];
        int relleno =2;
        // 2 llenar la matriz numeros pares desde el 2
        for (int i = 0; i < 3; i++) {// ciclo para las filas
            for (int j = 0; j < 3; j++) {// ciclo para las columnas vertical
                matriz[i][j]=relleno;
                relleno += 2;
            }
        }
        // 3 imprimer la matriz
         for (int i = 0; i < 3; i++) {// ciclo para las filas
            for (int j = 0; j < 3; j++) {
                System.out.print(" - " +matriz[i][j]+ " - ");
                }
             System.out.println("");
                    
     
    }
  }
}

