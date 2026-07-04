public class Arr1 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 3, 3, 5, 6, 6, 7, 7, 7, 8, 8};
        
        boolean[] visited = new boolean[arr.length];

        for (int i = 0; i < arr.length; i++) {
            if (visited[i]) {
                continue;

            }
            
            int count = 1;

            for(int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                    visited[j] = true;
                }
            }
            System.err.println(arr[i] + " occurs" + count + "timme(s");
        }
        
    }
}