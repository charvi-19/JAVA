import java.util.Scanner;
public class PerfectNo {
    // for perfect number take input in variable
    // step 2 : find the factors
    // a. we run a loop from 1 to num or the number whose remainder is  o with that number is factor to that numbewr after dinad all the factor 
    // and then make a sum annd put it in another variable
    //step 3 if num is equal to the sum of factors then tht number is a perfect number other wise that is not a perfect number

    // factors we want to find
    // b. we check if the number is divisible by ifind 
    // c. if it is, we add it to the sum
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number to check if it's perfect: ");
        int num = scanner.nextInt();
        int sum = 0;

        // Find factors and calculate sum
        for (int i = 1; i < num; i++) {
            if (num % i == 0) {
                sum += i;
            }
        }

        // Check if the number is perfect
        if (sum == num) {
            System.out.println(num + " is a perfect number.");
        } else {
            System.out.println(num + " is not a perfect number.");
        }
    }
}

// 45 = 1 , 3, 5, 9, 15, 45
// 37 = 1, 37