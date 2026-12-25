/*
Practice Problem: Write a program that swaps the values of two variables using a third temporary variable and prints the result.

Exercise Purpose: To understand how data is stored in variables and how a temporary holding variable can be used to exchange values between two variables without losing data.

Given Input: a = 5, b = 10

Expected Output:

Before swap: a = 5, b = 10
After swap:  a = 10, b = 5
*/

public class Main {
    public static void main(String[] args){
        int a = 5;
        int b = 10;
        int temp;
        System.out.printf("Before swap: a = %d, b = %d\n",a,b);
        temp = a;
        a = b;
        b = temp;
        System.out.printf("After swap: a = %d, b = %d\n",a,b);
    }
}
