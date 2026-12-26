package Group_Anagrams;
import java.util.*;
public class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for(int i=0; i<strs.length; i++){
            StringBuilder sb = new StringBuilder();
            int[] freq = new int[26];

            for(char c : strs[i].toCharArray()){
                freq[c - 'a']++;
            }

            for(int val : freq){
                sb.append(val);
                sb.append("#");
            }

            List<String> sl = map.getOrDefault(sb.toString(), new ArrayList<>());
            sl.add(strs[i]);
            map.put(sb.toString(), sl);
        }

        return new ArrayList<>(map.values());
    }
}