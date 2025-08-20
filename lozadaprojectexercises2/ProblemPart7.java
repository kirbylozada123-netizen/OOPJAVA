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
public class ProblemPart7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int Sum = (0); int Num = 0;
    
        while (true) {
            
            System.out.print("Enter a number: ");

            if (sc.hasNextInt())
            {
                
                if (Num == 0) {
                    break;
                }
                Sum += Num;
            } else {
                System.out.println("Error: invalid number!");
                sc.next();
                System.out.println("Expected Output: ");
                
                
            }
        }
    }
    
}
