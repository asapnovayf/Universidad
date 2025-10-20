
package arreglos;

import java.util.Scanner;

public class TallerClaseNo1 {

   public static void main(String[] args) {
       // --- Solicitar la cantidad de notas ---
       try (Scanner scanner = new Scanner(System.in)) {
           // --- Solicitar la cantidad de notas ---
           int cantidadNotas;
           do {
               System.out.print("Ingrese la cantidad de notas (mínimo 2): ");
               cantidadNotas = scanner.nextInt();
               if (cantidadNotas < 2) {
                   System.out.println(" Debe ingresar al menos 2 notas.\n");
               }
           } while (cantidadNotas < 2);
           // --- Declarar el arreglo para almacenar las notas ---
           double[] notas = new double[cantidadNotas];
           double sumaNotas = 0;
           // --- Ingresar cada nota con validación ---
           for (int i = 0; i < cantidadNotas; i++) {
               double nota;
               do {
                   System.out.print("Ingrese la nota " + (i + 1) + " (entre 0 y 5): ");
                   nota = scanner.nextDouble();
                   if (nota < 0 || nota > 5) {
                       System.out.println("Nota inválida. Debe estar entre 0 y 5");
                   }
               } while (nota < 0 || nota > 5);
               notas[i] = nota;
               sumaNotas += nota;
           }
           // --- Calcular el promedio ---
           double promedio = sumaNotas / cantidadNotas;
           // --- Imprimir las notas y el promedio ---
           System.out.println("Notas ingresadas:");
           for (int i = 0; i < cantidadNotas; i++) {
               System.out.println("Nota " + (i + 1) + ": " + notas[i]);
           }
           System.out.println("Promedio final: " + String.format("%.2f", promedio));
       }
   }
}