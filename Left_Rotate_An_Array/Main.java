package Left_Rotate_An_Array;

import java.util.Arrays;

public class Main {
    public static int[] reverseArr(int i, int j, int[] arr){
        int swap = 0;
        while(i<j){
            swap = arr[i];
            arr[i] = arr[j];
            arr[j] = swap;
            i++;
            j--;
        }
        return arr;
    }
    public static void main(String[] args) {
        int[] arr = {8, 9, 5, 1, 7, 6};

        int k = 2, n = arr.length;


        k = k%n;

        reverseArr(0, k-1, arr);
        reverseArr(k, n-1, arr);
        reverseArr(0, n-1, arr);

        System.out.println(Arrays.toString(arr));


    }
}
