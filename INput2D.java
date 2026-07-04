import java.util.*;

public class INput2D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the row length");
        int row = sc.nextInt();
        System.out.println("Enter the column length");
        int coloumn = sc.nextInt();
        System.out.println("Enter the elements");
        int[][] arr = new int[row][coloumn];

        int sum = 0;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < coloumn; j++) {
                arr[i][j] = sc.nextInt();
                if(i==0||i+j==arr.length||i==arr.length-1){
                        sum+=arr[i][j];
                        
                    }
                    

            }
            System.out.println("SUM" + sum);
            System.out.println();
        }
    }

    }

