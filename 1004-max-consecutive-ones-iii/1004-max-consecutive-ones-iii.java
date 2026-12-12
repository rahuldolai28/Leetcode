class Solution {
    public int longestOnes(int[] nums, int k) {
        int left = 0;
        int zeroCount = 0;
        int max = 0, size = 0;
        for (int right = 0; right < nums.length; right++) {
            if(nums[right] == 0) {
                zeroCount++;
                while (zeroCount > k) {
                    if (nums[left] == 0)
                        zeroCount--;
                    left++;
                }
            }
            size = right - left + 1;
            max = Math.max(max, size);
        }
        return max;
    }
}