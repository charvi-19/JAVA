public class HollowShap {
    public static void hollowRectangle(int rows, int cols) {
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= cols; j++) {
                if (i == 1 || i == rows || j == 1 || j == cols) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public static void hollowSquare(int size) {
        hollowRectangle(size, size);
    }

    public static void hollowTriangle(int height) {
        for (int i = 1; i <= height; i++) {
            for (int j = 1; j <= i; j++) {
                if (i == height || j == 1 || j == i) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        System.out.println("Hollow Rectangle:");
        hollowRectangle(5, 10);

        System.out.println("\nHollow Square:");
        hollowSquare(6);

        System.out.println("\nHollow Triangle:");
        hollowTriangle(6);
    }
}
// diamond, rhombus, parallelogram pattern important 5 marks


// Scanner input
