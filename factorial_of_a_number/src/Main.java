/*
Practice Problem: Write a program that reads a non-negative integer from the user and prints its factorial.

Exercise Purpose: To practice using a loop to accumulate a running product, and to understand how a result is built up incrementally across multiple iterations.

Given Input: n = 6

Expected Output: Factorial of 6 = 720
*/


import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int temp = 1;
        while (num < 0) {
            System.out.print("Enter a non-negative number: ");
            num = sc.nextInt();
        }

        if(num == 0 || num == 1){
            System.out.printf("Factorial of %d is 1%n",num);
        }else {
            for(int i = num; i > 1; i--) {
                temp *= i;
            }
            System.out.printf("Factorial of %d is %d%n",num,temp);
        }



        sc.close();
    }
}
