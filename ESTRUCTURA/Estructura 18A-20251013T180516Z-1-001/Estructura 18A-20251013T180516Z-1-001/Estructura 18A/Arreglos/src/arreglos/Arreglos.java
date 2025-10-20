/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package arreglos;

import java.util.Scanner;
import javax.swing.JOptionPane;

/**
 *
 * @author uestudiantes
 */
public class Arreglos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        // TODO code application logic here

   
    
    Scanner leerDatos = new Scanner (System.in);
    System.out.println("Dame tu edad: ");
    float edad = leerDatos.nextFloat();
    System.out.println("Edad leida: "+edad);
    
    float promedio = Float.parseFloat(
            JOptionPane.showInputDialog("Dame tu promedio"));
    JOptionPane.showMessageDialog(null, "Tu promedio: "+promedio);
            
    
}
}
