/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package arreglos;

/**
 *
 * 
 */
public class Matrices {

    public static void main(String[] args) {
       //1. Declaracion de matriz
       double matriz [][] = new double[3][3];
       int relleno = 2;
       //2. Llenar la matriz con numeros pares partiendo desde el numero 2
        for (int i = 0; i < 3; i++) {//ciclo para las filas -> horizontales
            for (int j = 0; j < 3; j++) {//ciclo para la columnas vertical
               matriz[i][j]=relleno;
               relleno+=2;//itera o aumenta de dos en dos
                
            }
        }
       //3. Impresion de matrices
       for (int i = 0; i < 3; i++) {//ciclo para las filas -> horizontales
            for (int j = 0; j < 3; j++) {//ciclo para la columnas vertical
                System.out.print(" - "+matriz[i][j]+" - ");
                
            }
            System.out.println("");
        }
    }
    
}
