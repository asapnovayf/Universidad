/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package arreglos;

import javax.swing.JOptionPane;

/**
 * Pedir el tamaño del arreglo, llenarlo con múltiplos de 3 y 5, e imprimirlo.
 */
public class TallerClase2 {
    public static void main(String[] args) {
        int tamañoArreglo = Integer.parseInt(JOptionPane.showInputDialog("Dame el tamaño del arreglo: "));
        int myArray[] = new int[tamañoArreglo];
        
        int numeroRelleno = 1;  
        int contador = 0;       
        
        // llena el arreglo
        while (contador < tamañoArreglo) {
            if (numeroRelleno % 3 == 0 && numeroRelleno % 5 == 0) {
                myArray[contador] = numeroRelleno;
                contador++;
            }
            numeroRelleno++;
        }

        // imprimir el arreglo
        System.out.print("El arreglo con múltiplos de 3 y 5 es: ");
        for (int i = 0; i < tamañoArreglo; i++) {
            System.out.print(myArray[i] + " ");
        }
    }
}

