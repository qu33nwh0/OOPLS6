/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.testproject;

/**
 *
 * @author 30010518
 */
public class calculator {
    public static double calculateAverage(int scores[]) {
        int total = 0;
        int count = scores.length;
        
        for (int i = 0; i<count; i++) {
            total += scores[i];
        }
        
        return total / count;
        } 
}
