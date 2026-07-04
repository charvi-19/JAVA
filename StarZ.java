import java.util.Scanner;

public class StarZ {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("--- 'Z' Shape Sum Calculator ---");
        System.out.print("Enter the size (N) for the NxN square matrix: ");
        int N = sc.nextInt();

        if (N <= 0) {
            System.out.println("Matrix size must be a positive integer.");
            return;
        }

        // --- 1. Input Matrix ---
        int[][] matrix = new int[N][N];
        System.out.println("Enter the elements of the " + N + "x" + N + " matrix:");

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        sc.close();

        // --- 2. Calculate Z-shape sum ---
        int sum = 0;
        System.out.println("\n--- Z-Shape Elements Highlighted ---");

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (i == 0 || i == N - 1 || i + j == N - 1) { // Z-shape condition
                    sum += matrix[i][j];
                    System.out.print("[" + matrix[i][j] + "]\t");
                } else {
                    System.out.print(matrix[i][j] + "\t");
                }
            }
            System.out.println();
        }

        // --- 3. Display Result ---
        System.out.println("\n--- Calculation Result ---");
        System.out.println("The calculated sum for the 'Z' shape is: " + sum);
    }
}