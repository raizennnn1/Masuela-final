import java.util.*;
 
public class masuela8
 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
           int[] A = {1, 2, 3, 4, 5};
        int[] B = new int[A.length];
 
        for (int i = 0; i < A.length; i++)
            B[i] = A[i];
 
        System.out.println(Arrays.toString(B));
    
        }
    }