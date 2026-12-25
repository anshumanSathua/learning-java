/*
Practice Problem: Write a Java program to calculate the sum of the first N natural numbers using a while loop.

Purpose: This exercise helps you practice the while loop structure and the accumulator pattern, a foundational technique used in iterative algorithms and running totals.

Given Input: n = 10

Expected Output: Sum = 55
*/

import  java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("enter a number: ");
        int num = scanner.nextInt();
        int sum = 0;

        while(num > 0){
            sum += num;
            num--;
        }

        System.out.println("Sum = " + sum);

        scanner.close();
    }
}
