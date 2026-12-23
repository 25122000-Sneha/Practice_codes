package Duplicate_Elems_In_Array;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        int[] arr = {1, 8, 9, 5, 7, 6, 9, 1, 8};

        Set<Integer> set = new HashSet<>();
        Set<Integer> dups = new HashSet<>();

        for(int i=0; i<arr.length; i++){
            if(!set.contains(arr[i])){
                dups.add(arr[i]);
            }
        }
        System.out.println(dups);
    }
}
