package Check_If_Array_Is_Sorted;

public class Main {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 0};

        boolean isSorted = true;

        for(int i=1; i<arr.length; i++){
            if(arr[i] < arr[i-1]){
                isSorted = false;
                break;
            }
        }

        if(isSorted){
            System.out.println("Sorted!");
        }
        else{
            System.out.println("Not sorted");
        }
    }
}
