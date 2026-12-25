/*
Exercise 4: Rectangle Area & Perimeter
Practice Problem: Write a program that takes the length and width of a rectangle as input and calculates and prints both its area and its perimeter.

Exercise Purpose: To practice using variables in multiple arithmetic formulas within the same program and to reinforce formatted output with descriptive labels.

Given Input: length = 8, width = 5

Expected Output:

Area      = 40
Perimeter = 26
*/

import java.util.Scanner;

public class Main {
    public static void main(String[]args){
        double length, width, area, perimeter;
        Scanner scanner =  new Scanner(System.in);
        System.out.print("Enter length: ");
        length = scanner.nextDouble();
        System.out.print("Enter width: ");
        width = scanner.nextDouble();
        area = length*width;
        perimeter = (length+width)*2;
        System.out.printf("The area of the rectangle is %.2f\n",area);
        System.out.printf("The perimeter of the rectangle is %.2f",perimeter);

        scanner.close();
    }
}
