/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package studentscores;

import java.util.Scanner;

/**
 *
 * @author 30010518
 */
    public class StudentScores {
    public static void main (String args[]) {
        double array [] = new double [10] ;
        double sum = 0.0, avg = 0.0 ;
        Scanner keyboard = new Scanner(System.in) ;
        System.out.println("Enter scores of 10 students");
        
        for (int i =0; i < array.length; i++){
            array[i] = keyboard.nextInt();
        }
        System.out.println("Display the scores of 10 students");
        for (double element:array){
            System.out.println(element);
        }
        for (double element:array) {
            sum = sum + element;
            avg = sum / 10;
        }
        System.out.println("The average score of the class " + avg);    }
}
