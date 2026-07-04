public class PllaPrac {

    public static boolean checkPrime(int a) {
        for (int i = 2; i <= a; i++) {
            if (a % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int n = 2;
        int count = 0;
        while (count < 10) {
            if(checkPrime(n)) {
                System.out.println(n);
                count++;
            }
            n++;
        }
    }
}        
        
        
           /*int n =2;
        while(n != 64) {
            System.out.println(n);
            n *= 2;
        int i = 1;
        while (i <= 100) {
            System.out.println(i);
            i++; */
        /* int even = 2;
        int count = 0;
        while (count < 200) {
            System.out.println(even);
            even += 2;
            count++;
        */
        
// print 100 whole numbers from 1 to 100
//        for (int i = 1; i <= 100; i++) {
//            System.out.println(i);
//        } 