/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lozadaprojectexercises2;

import java.util.Scanner;

/**
 *
 * @author User
 */
public class ProblemPart6 {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter range: ");
        int range = sc.nextInt();

       
        for (int i = 1; i < range; i++) {
            for (int k = 1; k <= range; k++) {
                System.out.print((i * k) + "\t"); 
            }
            System.out.println(); 
        }
    }
    
    
}
