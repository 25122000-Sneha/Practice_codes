package Smallest_Elem_In_Array;

public class Main {
    public static void main(String[] args) {
        int[] arr = {8, 9, 5, 1, 7, 6};

        int min = Integer.MAX_VALUE;
        for(int i=0; i<arr.length; i++){
            if(arr[i] < min){
                min = arr[i];
            }
        }
        System.out.println("Min: "+min);
    }
}
