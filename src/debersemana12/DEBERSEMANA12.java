/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package debersemana12;

/**
 *
 * @author laptop
 */
public class DEBERSEMANA12 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args){
     
     int asientos [][]=new int [3][4];
     int serie=0;
     for(int i=0;i<3;i++)
     {
         for(int j=0;j<4;j++)
         {
             asientos[i][j]=serie;
             serie+=4;
             System.out.print("/"+asientos[i][j]+"/");
         }
          System.out.println();
     
                
         }       
             
    }
    
}
