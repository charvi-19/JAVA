public class DoWhile {
    public static void main(String[] args) {
       /*int a=10;
       do{
        System.err.println(a);
        a--;
         }while(a>10);
       }
         */
         int N = 100;
         int count = 0;
            do {
                count++;
                N = N/10;
                System.out.println(N);
                
            } while (N >= 0);
 
    // no print statement here, just to demonstrate the loop
        }
    }
    
