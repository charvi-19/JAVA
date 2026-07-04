public class starh {
public static int calculateAndPrintMatrixSum(int[][] matrix) {
        int sum_z = 0; // The variable 'z' for the sum, initialized to 0
        int rows = matrix.length;
        
        // Handle empty matrix or matrix with no columns in the first row
        if (rows == 0 || matrix[0].length == 0) {
            return 0; 
        }
        int cols = matrix[0].length;

        System.out.println("--- Matrix Elements ---");

        // Nested loops to iterate through the 2D array (matrix)
        for (int i = 0; i < rows; i++) { // Outer loop for rows
            for (int j = 0; j < cols; j++) { // Inner loop for columns
                
                // 1. Print the value of the matrix element
                System.out.print(matrix[i][j] + "\t");

                // 2. Calculate the sum (z)
                sum_z += matrix[i][j];
            }
            System.out.println(); // Newline after each row
        }

        return sum_z;
    }

    public static void main(String[] args) {
        // Define and initialize a 2D array (matrix)
        // This matrix is 3 rows x 4 columns
        int[][] matrix = {
            {1, 2, 3},
            {6, 7, 8},
            {9, 10, 11}
        };

        // Call the function to perform the operations
        int final_sum_z = calculateAndPrintMatrixSum(matrix);

        // Print the final result
        System.out.println("\n--- Calculation Result ---");
        System.out.println("The calculated sum 'z' in the matrix is: " + final_sum_z);
    }
    
}
