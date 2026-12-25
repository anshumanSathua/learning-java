/*
Practice Problem: Write a program that reads a year from the user and determines whether it is a leap year.

Exercise Purpose: To practice combining multiple conditions with && and || operators to implement a real-world rule that has more than one criterion.

Given Input: year = 2024

Expected Output: 2024 is a Leap Year
*/

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter year: ");
        int year = scanner.nextInt();
        if(year%400 == 0 || (year%4 == 0 && year%100 != 0)){
            System.out.printf("%d is a Leap Year", year);
        }else {
            System.out.printf("%d is not a Leap Year", year);
        }

        scanner.close();
    }
}
