/*
Practice Problem: Write a program that calculates compound interest given a principal, an annual interest rate, and a number of years.

Exercise Purpose: To learn how to use Math.pow() from Java’s built-in Math library and to understand the difference between simple and compound growth.

Given Input: principal = 1000.0, rate = 5.0, time = 3

Expected Output:

Amount after interest = 1157.625
Compound Interest     = 157.625
*/

import java.util.Scanner;
public class Main {
    public  static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter principle amount: ");
            double p = sc.nextDouble();

            System.out.print("Enter interest rate: ");
            double r = sc.nextDouble();

            System.out.print("Enter time in years: ");
            int y = sc.nextInt();

            double amountWithInterest = p * Math.pow((1+r/100),y);
            double interest = amountWithInterest - p;

            System.out.printf("Amount after interest = %.2f%n",amountWithInterest);
            System.out.printf("Compound Interest = %.2f",interest);
        }
    }
}
