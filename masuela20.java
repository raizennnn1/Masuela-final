import java.util.*;
 
public class masuela20

 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
                int[] arr = {10, 22, 35, 40, 15, 28};
 
        for (int x : arr)
            if (x % 2 == 0 && x > 20)
                System.out.println(x);
    }
}