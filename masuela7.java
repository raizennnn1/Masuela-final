import java.util.*;
 
public class masuela7
 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
           int[] arr = {1, 2, 3, 5, 8, 11};
        int sum = 0, count = 0;
 
        for (int x : arr) {
            if (x % 2 != 0) {
                sum += x;
                count++;
            }
        }
 
        double avg = (double) sum / count;
        System.out.println("Average of odd numbers = " + avg);
        }
    }