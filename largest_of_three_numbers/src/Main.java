/*
Practice Problem: Write a program that reads three integers from the user and prints the largest among them.

Exercise Purpose: To practice chaining if-else if-else conditions to compare multiple values and identify an extremum.

Given Input: a = 14, b = 37, c = 22

Expected Output: Largest = 37
*/

import  java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num1, num2, num3;
        System.out.print("Enter first number: ");
        num1 = scanner.nextInt();
        System.out.print("Enter second number: ");
        num2 = scanner.nextInt();
        System.out.print("Enter third number: ");
        num3 = scanner.nextInt();
        if (num1 > num2 && num1 > num3) {
            System.out.printf("Largest = %d%n", num1);
        }else if (num2 > num1 && num2 > num3) {
            System.out.printf("Largest = %d%n", num2);
        }else {
            System.out.printf("Largest = %d%n", num3);
        }

        scanner.close();
    }
}
