package com.example.demo;

import java.util.Scanner;

public class work {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number between 1 and 99:");
        try {
            int x = Integer.parseInt(scanner.nextLine());

            if (x > 0 && x < 100) {
                if (x % 3 == 0 && x % 5 == 0) {
                    System.out.println("fizzbuzz");
                } else if (x % 3 == 0) {
                    System.out.println("fizz");
                } else if (x % 5 == 0) {
                    System.out.println("Buzz");
                } else {
                    System.out.println(x);
                }
            } else {
                System.out.println("Number is not within the valid range (1-99).");
            }
        } catch (NumberFormatException e) {
            System.err.println("Invalid input. Please enter a valid integer.");
        } finally {
            scanner.close();
        }
    }
}
