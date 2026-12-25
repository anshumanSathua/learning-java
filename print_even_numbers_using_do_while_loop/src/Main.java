/*
*Practice Problem: Write a Java program to print all even numbers from 1 to N using a do-while loop.

Purpose: This exercise helps you practice the do-while loop structure, which guarantees at least one execution, and reinforces checking even numbers using the modulo operator.

Given Input: n = 10

Expected Output:

2
4
6
8
10
*/


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int count = 1;

        do{
            if(count % 2 == 0){
                System.out.println(count);
            }
            count++;
        }while(count <= num);

        sc.close();
    }
}
