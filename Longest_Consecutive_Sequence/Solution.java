package Longest_Consecutive_Sequence;

import java.util.*;
public class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int i=0; i<nums.length; i++){
            set.add(nums[i]);
        }
        int currNum = 0, count = 0, maxCount = 0;
        for(int val : set){
            if(!set.contains(val - 1)){
                currNum = val;
                count=1;

                while(set.contains(currNum + 1)){
                    currNum ++;
                    count ++;
                }
            }
            maxCount = Math.max(count, maxCount);
        }
        return maxCount;
    }
}
