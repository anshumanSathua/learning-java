/*
Practice Problem: Write a program that takes a number as input and prints both its square and its cube.

Exercise Purpose: To practice performing repeated multiplication on a variable and to get familiar with using Math.pow() as an alternative to manual multiplication.

Given Input: num = 4

Expected Output:

Square of 4 = 16
Cube of 4   = 64
*/

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        int num;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        num = scanner.nextInt();

        int square = (int)Math.pow(num,2);
        int cube = (int)Math.pow(num,3);
        System.out.printf("Square of %d = %d%n", num, square);
        System.out.printf("Cube of %d = %d%n", num, cube);

        scanner.close();
    }
}
