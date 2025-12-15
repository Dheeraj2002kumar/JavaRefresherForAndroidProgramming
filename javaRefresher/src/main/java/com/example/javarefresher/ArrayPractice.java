package com.example.javarefresher;

import java.util.ArrayList;

public class ArrayPractice {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};
        System.out.println(numbers[1]);

        for (int number : numbers){
            System.out.print(number + " ");
        }
        System.out.println();

        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        System.out.println("The sum of the array is: " + sum);

        ArrayList <Integer> number = new ArrayList<>();
        number.add(10);
        number.add(20);
        number.add(30);

        for (int num : number){
            System.out.print(num + " ");
        }

        // perfor CRUD operation
        number.add(40);
        System.out.println();
        for (int num : number) {
            System.out.print(num + " ");
        }
        System.out.println();

        number.remove(2);
        for (int num : number) {
            System.out.print(num + " ");
        }
        System.out.println();

        // update
        number.set(1, 50);
        for (int num : number) {
            System.out.print(num + " ");
        }
        System.out.println();

        // read
        System.out.println(number.get(1));
        System.out.println(number.size());
        System.out.println(number.isEmpty());
        System.out.println(number.contains(10));
        System.out.println(number.indexOf(20));
        System.out.println(number.lastIndexOf(20));
        System.out.println(number.subList(0, 2));


        ArrayList p = new ArrayList();
        p.add(10);
        p.add("123");
        p.add(true);
        for (Object o : p){
            System.out.print(o + " ");
        }
        System.out.println();


        ArrayList <String> names = new ArrayList<>();
        names.add("Dheeraj");
        names.add("Raj");

        // perform CRUD operation
        names.add("Raju");
        for (String name : names) {
            System.out.print(name + " ");
        }
        System.out.println();

        // remove
        names.remove(1);
        for (String name : names) {
            System.out.print(name + " ");
        }
        System.out.println();

        // update
        names.set(1, "Raju");
        for (String name : names) {
            System.out.print(name + " ");
        }
        System.out.println();

        // read
        System.out.println(names.get(1));
        System.out.println(names.size());
        System.out.println(names.isEmpty());
        System.out.println(names.contains("Raj"));
        System.out.println(names.indexOf("Raj"));
        System.out.println(names.lastIndexOf("Raj"));
        System.out.println(names.subList(0, 2));
        System.out.println();

    }
}
