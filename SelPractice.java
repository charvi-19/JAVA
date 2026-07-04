import java.util.Scanner;

public class SelPractice {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("Enter the number of rows: " + n);
        for(int i = 0; i <= n; i++) {
            // i = 0; i =1
            // j = 0; j = 1 
            
            for(int j = 0; j < i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println();
    }

    }
