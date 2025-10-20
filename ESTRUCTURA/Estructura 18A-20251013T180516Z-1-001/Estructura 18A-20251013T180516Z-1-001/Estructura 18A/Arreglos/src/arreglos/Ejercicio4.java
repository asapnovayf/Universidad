/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package arreglos;

import java.util.Scanner;

/**
 *DS: cantidad de notas reprobadas
 *cantidad de notas aprobadas
 *DE: cantidad de notas
 *Condicion: 0-5 / aprobadas >=3 a 5
 */
public class Ejercicio4 {

    
    public static void main(String[] args) {
        int contadorAprobadas;
        int contadorReprobadas;
        int cantidadNotas;
        float nota;
        contadorAprobadas = 0;
        contadorReprobadas = 0;
        
        //Validar que la cantidad de notas sea valida >=2
        
        do {            
            //Leer que la cantidad de notas sea valida
            Scanner read = new Scanner(System.in);
            System.out.println("Ingresa la cantidad de Notas: ");
            cantidadNotas = read.nextInt();
            //read.close();
            if (cantidadNotas<2)System.out.println("Ingrese una cantidad valida");
        } while (cantidadNotas<2);
        for (int i = 0; i < cantidadNotas; i++) {
            Scanner read = new Scanner(System.in);
            System.out.println("Ingrese la nota "+i+":");
            nota = read.nextFloat();
            if((nota>0)&&(nota<=5)){
                if(nota>=3) contadorAprobadas++;
                else contadorReprobadas++;
            }else{
                System.out.println("Nota Invalida:)");
                i--;
            }
        }
        System.out.println("Cantidad de aprobadas: "+contadorAprobadas);
        System.out.println("Cantidad de notas reprobadas: "+contadorReprobadas);
    }
    
 
    
}
