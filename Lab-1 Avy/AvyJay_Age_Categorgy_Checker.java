/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.avyjay_age_categorgy_checker;

import java.util.Scanner;

/**
 *
 * @author Avy Jay E. Dahiroc
 */
public class AvyJay_Age_Categorgy_Checker {

    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter your age");
        int age = input.nextInt();
        if (age<13){
            System.out.println("You are a child");
        } else if(age<=19){
            System.out.println("You are a teenager");
        } else{
            System.out.println("You are a adult");
        }

    }
}
