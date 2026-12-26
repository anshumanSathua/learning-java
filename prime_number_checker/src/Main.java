/*
Practice Problem: Write a program that reads a positive integer and determines whether it is a prime number.

Exercise Purpose: To practice using a for loop with an early-exit break and a boolean flag to test a condition across multiple iterations before reaching a conclusion.

Given Input: num = 29

Expected Output: 29 is a Prime Number
*/

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        boolean isPrime = true;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                isPrime = false;
            }
        }
        if (isPrime) {
            System.out.println(num+" is a Prime Number");
        }else{
            System.out.println(num+" is not a Prime Number");
        }

        sc.close();
    }
}
