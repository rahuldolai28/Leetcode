class Solution {
    public int maxSubArray(int[] nums) {
        if(nums.length == 0){
            return 0;
        }
        int maxSum = nums[0];
        int currSum = 0;
        for(int n : nums){
            currSum = Math.max(currSum+n, n);
            maxSum = Math.max(maxSum, currSum);
        }
        return maxSum;
    }
}