/*
Practice Problem: Write a program that reads an integer from the user and prints whether it is even or odd.

Exercise Purpose: To learn how to use the modulo operator % and an if-else statement to make a decision based on a condition.

Given Input: num = 7

Expected Output: 7 is Odd
*/

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();

        if(num % 2 == 0){
            System.out.printf("%d is even",num);
        }else {
            System.out.printf("%d is odd",num);
        }

        scanner.close();
    }
}
