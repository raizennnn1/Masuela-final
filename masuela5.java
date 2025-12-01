import java.util.*;
 
public class masuela5
 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
          int[] arr = {2, 4, 9, 7, 1, 10};
        int find = 7;
 
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == find) {
                System.out.println("Found at index " + i);
                break;
            }
        }
    }
 }