/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */


public class ejercicio4g3 {

   
    public static void main(String[] args) {
        
        char matriz[][]=new char[5][5];
        for(int f=0;f<5;f++){
            for(int c=0;c<5;c++){
                if(f==c)matriz [f][c]='0';
                else matriz[f][c]='*';
                    
            }
        }
         for(int f=0;f<5;f++){
             for(int c=0;c<5;c++){
                 System.out.println(""+matriz[f][c]+"");
             }
             System.out.println("");
         }
      
    }
    
}
