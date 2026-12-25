/*
Practice Problem: Write a program that reads two numbers and an operator (+, -, *, /) from the user and prints the result of the chosen operation.

Exercise Purpose: To learn the switch statement as a cleaner alternative to a long chain of if-else if blocks when branching on a single value.

Given Input: a = 10, b = 4, operator = *

Expected Output: Result = 40.0
*/

import  java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first number: ");
        double num1 = scanner.nextDouble();
        System.out.print("Enter second number: ");
        double num2 = scanner.nextDouble();
        System.out.print("Choose an operator(+, -, *, /): ");
        String operator = scanner.next();
        String result = switch(operator){
            case "+" -> String.valueOf(num1 + num2);
            case "-" -> String.valueOf(num1 - num2);
            case "*" -> String.valueOf(num1 * num2);
            case "/" -> (num2 == 0)?"Can not be divided by zero":String.valueOf(num1 / num2);
            default -> "Invalid operator!";
        };

        System.out.println("Result : "+result);

        scanner.close();
    }
}
