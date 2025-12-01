import java.util.*;
 
public class masuela11
 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
         int[] arr = {10, 20, 30, 40, 50};
 
        for (int i = 0; i < arr.length; i += 2)
            System.out.println(arr[i]);
    }
}