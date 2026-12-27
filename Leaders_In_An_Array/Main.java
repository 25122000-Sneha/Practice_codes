package Leaders_In_An_Array;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        int[] arr = {16, 17, 4, 3, 5, 2};

        List<Integer> res = new ArrayList<>();
        int max = Integer.MIN_VALUE;

        for(int i=arr.length-1; i>=0; i--){
            if(arr[i] > max){
                res.add(arr[i]);
                max = arr[i];
            }
        }
        Collections.reverse(res);
        System.out.println(res);
    }
}
