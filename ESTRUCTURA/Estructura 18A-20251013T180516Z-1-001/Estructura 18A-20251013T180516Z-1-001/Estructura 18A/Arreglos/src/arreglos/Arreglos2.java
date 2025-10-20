/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package arreglos;

public class Arreglos2 {


    public static void main(String[] args) {
        
        //1. Declaracion de arreglo 
        int []numeros= new int[6];
        //2. Llenado de arreglo 
        numeros [0]=5;
        numeros [1]=10;
        numeros [2]=3;
        numeros [3]=4;
        numeros [4]=6;
        numeros [5]=9;   
        
        //3. Impresion de arreglo
        for (int i = 0; i < 6; i++) {
            System.out.println(numeros[i]);
        }
        System.out.println("******************************");
        
        //4. Impresion con variacion
        for (int e : numeros) {
            System.out.println(e);
            
        }
    } 
}
