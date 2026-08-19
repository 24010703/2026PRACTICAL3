/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.percentages2;

import java.util.Scanner;

/**
 *
 * @author 24010703
 */
public class Percentages2 {

    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
        
        System.out.println("Enter First Number: ");
        double a = input.nextDouble();
        
        System.out.println("Enter Second Number: ");
        double b = input.nextDouble();
        
        computePercent(a, b);
        computePercent(b, a);
        
        input.close();
    }
    public static void computePercent(double a, double b) {
    double percent = (a / b)*100;
    System.out.println(a + " is " + percent + " percent of " + b);
}
}