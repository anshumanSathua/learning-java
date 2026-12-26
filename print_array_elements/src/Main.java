/*
Practice Problem: Write a program that declares and initializes an integer array, then iterates through it and prints each element on a single line separated by spaces.
Exercise Purpose: To learn how to declare and initialize an array in Java, access elements by index, and traverse the entire array using both a standard for loop and an enhanced for-each loop.

Given Input: arr = {10, 20, 30, 40, 50}

Expected Output: 10 20 30 40 50
*/

public class Main {
    public static void main(String[] args){
        int[] nums = {10, 20, 30, 40, 50};
        // for loop
//        for(int i = 0;i<nums.length;i++){
//            System.out.print(nums[i]+" ");
//        }

        // Enhanced for loop
        for(int i :nums){
            System.out.print(i+" ");
        }
    }
}
