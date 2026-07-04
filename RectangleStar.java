
public class RectangleStar {
    public static void main(String[] args) {
        int num = 1; // print numbers from 1 to 20 in table format 

        int rows = 4; // number of rows 
        int cols = 5;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
            System.out.printf("%2d ", num);
            num++;
        }
        System.out.println(); 
    /*Scanner sc = new Scanner(System.in);
    System.out.print("Enter the number of rows: ");
    int n = sc.nextInt();
    for (int i = 1; i <=  n; i++) {
    System.out.print(i + " ");*/
        }

    }
}

        