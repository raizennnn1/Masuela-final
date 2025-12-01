import java.util.*;
 
public class masuela2
 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] arr = {7, 3, 7, 4, 7, 2, 1, 7, 9, 7};
        int count = 0;
 
        for (int x : arr)
            if (x == 7)
                count++;
 
        System.out.println("Number of 7's: " + count);
    }
    }


