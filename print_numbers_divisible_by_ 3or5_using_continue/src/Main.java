/*
Practice Problem: Write a Java program to print all numbers from 1 to N that are divisible by 3 or 5, skipping the rest using the continue statement.

Purpose: This exercise helps you practice using continue to skip loop iterations and combine it with conditional logic and the modulo operator, a common pattern for filtering values in a loop.

Given Input: n = 20

Expected Output:

3
5
6
9
10
12
15
18
20
*/


import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        for(int i = 1; i<= num; i++){
            if(i%3 == 0 || i%5 == 0){
                System.out.println(i);
            } else {
                continue;
            }
        }

        sc.close();
    }
}
