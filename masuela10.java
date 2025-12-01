import java.util.*;
 
public class masuela10
 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
             int[] arr = {5, 7, 9, 4, 3};
 
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                System.out.println("First even number at index " + i);
                return;
            }
        }
    }
    }    