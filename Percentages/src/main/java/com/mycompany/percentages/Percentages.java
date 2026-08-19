/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.percentages;

/**
 *
 * @author 24010703
 */
public class Percentages {

    public static void main(String[] args) {
       double a = 3;
       double b = 8;
       
      computePercent(a, b);
      computePercent(b, a);
         
    }
public static void computePercent(double a, double b) {
    double percent = (a / b)*100;
    System.out.println(a + " is " + percent + " percent of " + b);
}
}
