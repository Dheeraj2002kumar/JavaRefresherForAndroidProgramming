package com.example.javarefresher;

public class CalculateIncomeTax {
    public static void main(String[] args) {
        // calculate income tax
        double income = 100000;
        double taxRate = 0.2;
        double tax = income * taxRate;
        System.out.println("The income tax is " + tax);
        System.out.println("The income tax is " + Math.round(tax));
    }
}
