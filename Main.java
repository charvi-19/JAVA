

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Strong Number 
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number to check if it's a strong number: ");
        int num = scanner.nextInt();
        int sum = 0;
        int originalNum = num;

        // Calculate the sum of factorials of digits
        while (num > 0) {
            int digit = num % 10; // helps to give us the remainder
            sum += factorial(digit);
            num /= 10; // help us to do the floor division and return the integer part
        }

        // Check if the number is strong
        if (sum == originalNum) {
            System.out.println(originalNum + " is a strong number.");
        } else {
            System.out.println(originalNum + " is not a strong number.");
        }
    }

    // Helper method to calculate factorial
    public static int factorial(int n) {
        int result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;

    }
}
