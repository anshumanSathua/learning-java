/*
Practice Problem: Write a program that reads a number from the user and prints its multiplication table from 1 to 10.
Exercise Purpose: To practice looping through a fixed range and using the loop counter as a multiplier in a formatted output statement.

Given Input: num = 7

Expected Output:

7 x 1  = 7
7 x 2  = 14
...
7 x 10 = 70
*/


import com.sun.security.jgss.GSSUtil;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        for(int i =1;i<=10;i++){
            System.out.printf("%d x %d = %d%n",num,i,num*i);
        }

        sc.close();
    }
}
