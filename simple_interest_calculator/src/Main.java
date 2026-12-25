/*
Exercise 5: Simple Interest Calculator
Practice Problem: Write a program that calculates simple interest given a principal amount, an annual interest rate, and a time period in years.

Exercise Purpose: To practice working with double (decimal) variables and applying a real-world mathematical formula in code.

Given Input: principal = 1000.0, rate = 5.0, time = 3

Expected Output: Simple Interest = 150.0
*/

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner =  new Scanner(System.in);
        double principal, interestRate, time, simpleInterest;
        System.out.print("Enter principal amount: ");
        principal = scanner.nextDouble();
        System.out.print("enter your interest rate: ");
        interestRate = scanner.nextDouble();
        System.out.print("Enter time period: ");
        time = scanner.nextDouble();

        simpleInterest = (principal*interestRate*time) / 100;
        System.out.printf("Simple interest is Rs. %.2f%n", simpleInterest);

        scanner.close();
    }
}
