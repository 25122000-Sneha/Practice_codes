package Squares_Of_A_Sorted_Array;

class Solution {
    public int[] sortedSquares(int[] nums) {
        int[] arr = new int[nums.length];
        int k = nums.length - 1;
        int i=0, j = nums.length - 1;
        
        while(k >= 0){
            if(Math.abs(nums[i]) > Math.abs(nums[j])){
                arr[k--] = nums[i]*nums[i];
                i++;
            }
            else{
                arr[k--] = nums[j]*nums[j];
                j--;
            }
        }
        return arr;

    }
}