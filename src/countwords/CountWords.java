/*Contributor 07/08/21 lu1 ex 2
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package countwords;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class CountWords {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
            String word = JOptionPane.showInputDialog ("Enter a word - 'stop' to stop");
         int count = 0;
      	
         while(!word.equalsIgnoreCase ("STOP")) //2.4 while ( word != "stop" )
         {
            count++;
            word = JOptionPane.showInputDialog ("Enter a word - 'stop' to stop");
         }
         System.out.println ("There total number of words entered " + count);
    }
    
}
