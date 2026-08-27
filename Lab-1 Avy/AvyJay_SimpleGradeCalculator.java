/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.avyjay_simplegradecalculator;

import java.util.Scanner;

/**
 *
 * @author Avy Jay E. Dahiroc
 */
public class AvyJay_SimpleGradeCalculator {

    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.println("Enter your test score");
        double test_score = input.nextDouble();
        if (test_score<=74){
            System.out.println("Needs Improvement");
        } else if (test_score>=75 && test_score<=89){
            System.out.println("Good");
        
    }

    }
}
