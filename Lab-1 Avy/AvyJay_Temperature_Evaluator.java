/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.avyjay_temperature_evaluator;

import java.util.Scanner;

/**
 *
 * @author Avy Jay E. Dahiroc
 */
public class AvyJay_Temperature_Evaluator {

    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.println("Enter today's temperature in Celsius");
        double temperature = input.nextDouble();
        if (temperature < 0){
            System.out.println("Freezing point");
        }else if (temperature<=25){
            System.out.println("Normal weather");
        }else{
            System.out.println("Hot weather");
        }

    }
}
