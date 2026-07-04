import java.util.Scanner;
public class DiagonalSUm {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the size of the square matrix (N): ");
        int n = scanner.nextInt();
        
        int[][] matrix = new int[n][n];
        
        System.out.println("Enter the elements of the matrix row-wise:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = scanner.nextInt();
            }
        }
        
        int sumPrincipal = 0;
        int sumSecondary = 0;
        for (int i = 0; i < n; i++) {
            sumPrincipal += matrix[i][i];               // principal diagonal
            sumSecondary += matrix[i][n - 1 - i];       // secondary diagonal
        }
        
        System.out.println("Sum of principal diagonal elements: " + sumPrincipal);
        System.out.println("Sum of secondary diagonal elements: " + sumSecondary);
        
        scanner.close();
    }
}

    /* public static void main(String[] args) {
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        int n = matrix.length;
        int sum = 0;

        for (int i = 0; i < n; i++) {
            for (int j =0; j<n;  j++){
                sum += matrix[i][i]; // Main diagonal
            if (i ==j ||  i + j == n - 1) {
                sum += matrix[i][n - i - 1]; // Secondary diagonal
            }

            }

            
        
        System.out.println("Sum of diagonal elements: " + sum);
    }
} */

