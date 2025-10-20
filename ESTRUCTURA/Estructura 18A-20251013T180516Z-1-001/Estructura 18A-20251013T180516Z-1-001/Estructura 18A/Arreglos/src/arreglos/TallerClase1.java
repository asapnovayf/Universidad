/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package arreglos;

import javax.swing.JOptionPane;

/**
 * Pedir la cantidad de notas, sacar el promedio de las notas, e imprimir el arreglo
 */
public class TallerClase1 {

    public static void main(String[] args) {
        float promedio = 0;
        float suma = 0; 
        float nota = 0;

        int cantidadNotas = Integer.parseInt(JOptionPane.showInputDialog("Dame la cantidad de Notas: "));

        float myArray[] = new float[cantidadNotas]; 

        for (int i = 0; i < cantidadNotas; i++) {
            nota = Float.parseFloat(JOptionPane.showInputDialog("Dame la nota " + (i + 1) + ": "));
            myArray[i] = nota;  
            suma += nota;       
        }

        promedio = suma / cantidadNotas;

        System.out.println("El promedio de notas es: " + promedio);

        System.out.print("Las notas ingresadas fueron: ");
        for (int i = 0; i < cantidadNotas; i++) {
            System.out.print(myArray[i] + " ");
        }
    }
}

