


/* 
    // Intialization in 2d array
    int[][] name= {{1,2,3},{4,5,6},{7,8,9},{10,11,12}};
    int[][] name = new int[4][3];
*/
public class TwoD {
        /*public static void main(String[] args) {
            int[][] data= {{1,2,3},{4,5,6},{7,8,9},{10,11,12}};
            for(int i=0; i<data.length; i++) {
                for(int j=0; j<data[i].length; j++){
                    System.out.print(data[i][j] + " ");
                }
                System.out.println();
            }
            System.out.println(data[3][2]);

        }*/


        public static main void printSumOfZ() {
            
            int[][] data = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
            };
            int sum = 0;
            for(int i=0; i<data.length; i++) {
                for(int j =0; j<data[i].length;j++){
                    if(i==0||i+j==data.length||i==data.length-1){
                        System.out.println(data[i][j]);
                        sum+=data[i][j];

                    }else{
                        System.out.print("  ");

                    }
                }
            }
            System.out.println("Sum of z: " + sum);
        }
    }

    