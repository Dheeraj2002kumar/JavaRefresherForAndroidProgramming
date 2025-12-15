package com.example.javarefresher;

public class pattern {
    public static void main(String[] args) {
        /*
        print the following pattern
        * * * * *
          * * * *
            * * *
              * *
                *
         */
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("  ");
            }
            for (int j = 1; j <= 5 - i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

    }
}
