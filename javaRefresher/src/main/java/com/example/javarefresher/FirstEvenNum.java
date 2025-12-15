package com.example.javarefresher;

public class FirstEvenNum {
    public static void main(String[] args) {
        // write a program to sum first n even number
        int n = 5;
        int sum = 0;

        for (int i = 1; i <= n; i++){
            sum += 2 * i;
        }

        System.out.println("The sum of first " + n + " even numbers is " + sum);
    }
}
