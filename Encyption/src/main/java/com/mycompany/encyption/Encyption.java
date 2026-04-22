/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.encyption;

/**
 *
 * @author Admin
 */
import javax.swing.*;
public class Encyption {

    public static void main(String[] args) 
    {
         String wrd, scram = "";
        int  length;
        char  at, next, lett;
        wrd = JOptionPane.showInputDialog("Enter any word").toUpperCase();
          length = wrd.length();
          System.out.println("Orginal word: \n"+ wrd);
          System.out.println("Encrypted word: ");  
        for(int w=0; w<wrd.length(); w++)
        {
          
            length = length-1;
            lett = wrd.charAt(length);
            next = (char)(lett +1);
            scram = scram + lett;
            
             
             System.out.print(next);
            
        }
        
    }
}
