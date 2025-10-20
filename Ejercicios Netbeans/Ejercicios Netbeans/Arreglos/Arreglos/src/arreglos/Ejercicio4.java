
package arreglos;

import java.util.Scanner;

public class Ejercicio4 {
 
    public static void main(String[] args) {
         int contadorApro;
         int contadorRepro;
         int cantidadNotas;
         float nota;
         contadorApro = 0;  
         contadorRepro = 0;
         //validar que la cantidad de notas sea válida >=2
         do{
             Scanner read = new Scanner(System.in);
             System.out.println("Ingresa la cantidad de notas:");
             cantidadNotas = read.nextInt();
             //read.close();
             if (cantidadNotas<2) System.out.println("Cantidad de notas invalida");
    } while (cantidadNotas<2);
        for (int i = 0; i < cantidadNotas; i++) {
            //leer notas
            Scanner read = new Scanner(System.in);
            System.out.println("ingrese la nota No"+i+":");
            nota = read.nextFloat();
            //verificar rango de nota 0 a 5
            if ((nota>=0) && (nota<=5)){
                if(nota>=3) contadorApro++;
                else contadorRepro++;
            }else{
                System.out.println("nota invalida");
                i--;
            }
            System.out.println("Cantidad de aprobadas:"+contadorApro);
            System.out.println("Cantidad de reprobadas:"+contadorRepro);
        }
}
}