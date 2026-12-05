class Solution {
    public int majorityElement(int[] nums) {
        int ans = nums[0];
        int count = 0;
        for (int n : nums) {
            if (count > (nums.length / 2))
                return ans;
            if (n == ans) {
                count++;
            } else {
                if (count == 0) {
                    ans = n;
                    count++;
                }
                else{
                    count--;
                }
            }
        }
        return ans;
    }
}