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
public class ProblemPart3 {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        
        System.out.print("Input the 1st number: ");
        int num1 = sc.nextInt();

        System.out.print("Input the 2nd number: ");
        int num2 = sc.nextInt();

        System.out.print("Input the 3rd number: ");
        int num3 = sc.nextInt();

        
        int greatest;

        if (num1 >= num2 && num1 >= num3) {
            greatest = num1;
        } else if (num2 >= num1 && num2 >= num3) {
            greatest = num2;
        } else {
            greatest = num3;
        }
        System.out.println("Expected Output: ");
        

        
        System.out.println("The greatest: " + greatest);

    }
    
}
