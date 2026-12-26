package 283_Move_Zeroes;

public class Solution {
    public void moveZeroes(int[] nums) {
        int j=0, swap = 0;
        for(int i=0; i<nums.length; i++){
            if(nums[i] != 0){
                swap = nums[i];
                nums[i] = nums[j];
                nums[j] = swap;
                j++;
            }
        }
    }
}
