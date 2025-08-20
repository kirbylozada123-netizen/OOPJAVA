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
public class ProblemPart9 {
    public static void main(String[] args) {
          Scanner sc = new Scanner(System.in);

        
        System.out.print("Input number of rows: ");
        int rows = sc.nextInt();

        
        for (int i = 1; i <= rows; i++) {
            
            for (int k = 1; k <= i; k++) {
                System.out.print(k);
            }
            
            System.out.println();
        }

    }
    
}
