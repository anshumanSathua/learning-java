/*
Practice Problem: Write a program that reads a number n from the user and prints the first n terms of the Fibonacci series.

Exercise Purpose: To practice maintaining and updating multiple variables inside a loop to produce a sequence where each term depends on the two that came before it.

Given Input: n = 8

Expected Output: 0 1 1 2 3 5 8 13
*/

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)){
            System.out.print("Enter a number: ");
            int num = sc.nextInt();
            if (num <= 0) {
                System.out.println("Please enter a positive integer.");
                return;
            }

            int prev = 0, next = 1;

            for(int i = 0; i < num; i++){
                System.out.print(prev+" ");
                next = prev + next;
                prev = next -prev;
            }
        }
    }
}
