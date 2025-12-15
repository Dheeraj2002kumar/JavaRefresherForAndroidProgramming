package com.example.javarefresher;

public class MyClass {
    public static void main(String[] args){
        System.out.println("Hello Android...");

        String name = "My name is Dheeraj";
        System.out.println(name);
        System.out.println(name.length());
        System.out.println(name.toUpperCase());

        int num1 = 10;
        int num2 = 20;
        System.out.println(num1+num2);

        int age = 32;
        System.out.println("My age is "+age);

        if (age > 18){
            System.out.println("You are eligible to vote");
        }else{
            System.out.println("You are not eligible to vote");
        }

        // for loop
        for (int i = 0; i < 10; i++){
            System.out.println(i);
        }
    }
}