package Reverse_Array;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        int[] arr = {1, 8, 9, 5, 7, 6};

        int i=0, j=arr.length-1;

        int swap = 0;

        while(i < j){
            swap = arr[i];
            arr[i] = arr[j];
            arr[j] = swap;
            i++;
            j--;
        }

        System.out.println(Arrays.toString(arr));

    }
}
