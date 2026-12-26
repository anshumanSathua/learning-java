/*
Practice Problem: Write a program that calculates and prints both the sum and the average of all elements in an integer array.

Exercise Purpose: To practice accumulating a running total across an array and performing a final calculation after the loop, while also handling the integer-to-decimal conversion needed for an accurate average.

Given Input: arr = {10, 20, 30, 40, 50}

Expected Output:

Sum     = 150
Average = 30.0
*/

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)){
            System.out.print("Enter the length of the array: ");
            int length = sc.nextInt();
            if(length<0){
                System.out.println("Invalid input");
                return;
            }
            int[] arr = new int[length];
            double sum = 0, average;
            for(int i = 0; i < length; i++){
                System.out.print("Enter element " + (i+1) + ": ");
                arr[i] = sc.nextInt();
                sum += arr[i];
            }
            average = sum/length;
            System.out.println("Sum = "+sum);
            System.out.println("Average = "+average);
        }
    }
}
