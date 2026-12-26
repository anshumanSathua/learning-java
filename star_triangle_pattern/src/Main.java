/*
Practice Problem: Write a program that reads a number n and prints a right-angled triangle made of asterisks, where row i contains i stars.

Exercise Purpose: To learn how to use nested loops – an outer loop to control the rows and an inner loop to control how many characters are printed on each row.

Given Input: n = 5

Expected Output:

*
* *
* * *
* * * *
* * * * *

*/

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)){
            System.out.print("Enter a number: ");
            int num = sc.nextInt();
            for(int i = 1; i <= num; i++){
                for(int j = 0; j < i; j++){
                    System.out.print("* ");
                }
                System.out.println();
            }
        }
    }
}
