package 268_Missing_Number;

public class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int sum = 0, expectedSum = 0;
        for(int i=0; i<=n; i++){
            expectedSum += i;
            
        }

        for(int i=0; i<n; i++){
            sum += nums[i];
        }

        return expectedSum - sum;
    }
}