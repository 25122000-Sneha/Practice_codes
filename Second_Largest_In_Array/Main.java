package Second_Largest_In_Array;

public class Main {
    public static void main(String[] args) {
        int[] arr = {1, 8, 9, 5, 7, 6};

        int max = Integer.MIN_VALUE, secMax = Integer.MIN_VALUE;

        for(int i=0; i<arr.length; i++){
            if(arr[i] > max){
                secMax = max;
                max = arr[i];
            }
            else if(arr[i] > secMax && secMax!=max){
                secMax = arr[i];
            }
        }

        System.out.println("Second max : "+secMax);
    }
}
