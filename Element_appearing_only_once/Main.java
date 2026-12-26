package Element_appearing_only_once;
    

public class Main {
    public static void main(String[] args) {
        int[] arr = {2, 3, 5, 4, 5, 3, 4};
        
        int xor = 0;

        for(int i=0; i<arr.length; i++){
            xor ^= arr[i];
        }

        System.out.println("Ans: "+xor);
    }
}


