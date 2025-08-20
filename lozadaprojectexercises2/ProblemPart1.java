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
public class ProblemPart1 {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        // Get input from the user
        System.out.print("Input number: ");
        int number = sc.nextInt();

        // Check if the number is positive or negative
        if (number >= 0) {
            System.out.println(number + " is positive");
        } else {
            System.out.println(number + " is negative");
        }

    }
    
}
