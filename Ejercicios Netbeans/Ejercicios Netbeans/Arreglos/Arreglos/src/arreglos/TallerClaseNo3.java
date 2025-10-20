
package arreglos;

import javax.swing.JOptionPane;
 

public class TallerClaseNo3 {


    public static void main(String[] args) {



        int tamaño = Integer.parseInt(JOptionPane.showInputDialog("Dame el tamaño del arreglo: "));


        int suma = 0;
        int []myArrary = new int[tamaño];
        for (int i = 0; i < tamaño; i++) {
            myArrary[i]= i+1;
            suma+=myArrary[i];

        }


        System.out.println("La suma del contenido del arreglo es: "+ suma);

        for (int i = 0; i < tamaño; i++) {
            System.out.print("  "+ myArrary[i]+ "  ");
        }

   }
}
 