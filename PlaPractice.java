public class PlaPractice {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
        for (int j = 1; j <= 10; j++) {
        System.out.printf("%2d x %2d = %3d   ", j, i, j * i);
        }
        System.out.println();
    }
         
    }
}
        /*  for (int i = 1; i <= 100; i++) {
           System.out.println(i);
           int count;
           for (int j = 0; j <= 200; j += 2) {
            count = j / 2 + 1;
            System.out.println(count);

            }
         } */
    // Assessment : print table column wise

    /* for (int i = 1; i <= 10; i++) {
            System.out.println("Table of " + i + ":");
            for (int j = 1; j <= 10; j++) {
                System.out.println(i + " x " + j + " = " + (i * j));
            }
            System.out.println();
        } */
       // can be done using formatting 