import java.util.*;
 
public class masuela18

 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] arr = {4, 7, 2, 7, 9};
 
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    System.out.println("Duplicate found: " + arr[i]);
                    return;
                }
            }
        }
 
        System.out.println("No duplicates.");
    }
}