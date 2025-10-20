
package arreglos;

public class TallerClase7 {
    
    public static void main(String[] args) {
        int matriz [][] = new int [6][6];
        for (int i=0; i<6; i++) {
            for (int j=0; j < 6; j++) {
                if((i+j)==5){
                    matriz[i][j]=0;
                }else {
                    matriz[i][j] =1;        
                }
            }
        }   
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 6; j++) {
                 System.out.print(" { "+matriz[i][j]+" } ");
            }
            System.out.println("");
        }
    }
    
}
