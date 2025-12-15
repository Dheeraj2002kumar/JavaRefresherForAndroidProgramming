package com.example.javarefresher;

public class functionPractice {

    public static double average(int num1, int num2, int num3){
        return (num1+num2+num3)/3.0;
    }

    public static double averageplase1(int num1, int num2, int num3){
        double d = (num1+num2+num3)/3.0;
        return d + 1;
    }

    public static void main(String[] args) {

        int num1 = 10;
        int num2 = 20;
        int num3 = 5;

        double avg = average(num1, num2, num3);
        System.out.println("The average is: " + avg);

        double avg1 = averageplase1(num1, num2, num3);
        System.out.println("The average + 1 is : " + avg1);

        ClassEx obj = new ClassEx();
        obj.method1();

        ClassEx2 obj2 = new ClassEx2();
        obj2.method1();
        obj2.method2();

    }
}
