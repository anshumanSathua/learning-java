/*
Practice Problem: Write a program that takes two numbers as input and prints their sum.

Exercise Purpose: To practice reading user input with the Scanner class and performing basic arithmetic operations in Java.

Given Input: a = 12, b = 28

Expected Output: Sum = 40
*/


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int num1, num2, sum;
        System.out.print("Enter first number: ");
        num1 = scanner.nextInt();
        System.out.print("Enter second number: ");
        num2 = scanner.nextInt();

        sum = num1 + num2;
        System.out.printf("The sum of %d and %d is %d", num1, num2, sum);


        scanner.close();
    }
}
