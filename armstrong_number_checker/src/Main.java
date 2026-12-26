/*
Practice Problem: Write a program that checks whether a given number is an Armstrong number. A number is Armstrong if the sum of its digits each raised to the power of the total number of digits equals the number itself (e.g., 153 = 1³ + 5³ + 3³).

Exercise Purpose: To combine digit extraction from a while loop with Math.pow(), and to practice counting digits before using that count in a calculation.
Given Input: num = 153

Expected Output: 153 is an Armstrong Number

*/

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter a number: ");
            int num = sc.nextInt();
            if (num < 0) {
                System.out.println(num + " is not an Armstrong Number");
                return;
            }
            int digits = (num == 0)?1:(int)Math.log10(num)+1;
            int sum = 0, original = num;

            while(num != 0){
                int digit = num % 10;
                sum += power(digit, digits);
                num /= 10;
            }

            System.out.println(original + (sum == original ? " is an Armstrong Number" : " is not an Armstrong Number"));
        }
    }
    private static int power(int base, int exponent) {
        int result = 1;
        for(int i=0; i<exponent; i++){
            result *= base;
        }
        return result;
    }
}
