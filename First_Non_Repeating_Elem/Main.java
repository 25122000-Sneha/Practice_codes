package First_Non_Repeating_Elem;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        int[] arr = {1, 8, 9, 5, 7, 6, 9, 1, 8};

        Map<Integer, Integer> map = new LinkedHashMap<>();
        for(int i=0; i<arr.length; i++){
            map.put(arr[i], map.getOrDefault(arr[i], 0)+1);
        }
        
        for(Map.Entry<Integer, Integer> e : map.entrySet()){
            if(e.getValue() == 1){
                System.out.println(e.getKey());
                return;
            }
        }

    }
}
