import java.util.Scanner;

public class Rotation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of the array: ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        System.out.println("Enter " + size + " elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter number of positions to rotate: ");
        int n = sc.nextInt();   
        n = n % size;
        
        for(int i =0 ; i<n; i++){
            // Handle cases where positions > size
            int temp = arr[size - 1]; //arr[4]
            for(int j = size - 1; j > 0; j--){ //  j 4, 3 ,2 ,1, 
                 // j=4 arr[4] = arr[3]
                 // j=3 arr[3] = arr[2]
                 // j=2 arr[2] = arr[1]
                 // j=1 arr[1] = arr[0] 
                arr[j] = arr[j - 1];
            }
            arr[0] = temp;

            // Print the array after each rotation  
            for(int k = 0; k < size; k++){
                System.out.print(arr[k] + " ");
            }
            System.out.println();

        }

        sc.close();
    }
}

// [1,2,3,4,5] n=2
// [4,5,1,2,3]
// 51234
//45123