class Solution {
    public int maxProduct(int[] nums) {
        int ans = nums[0];
        int max = nums[0];
        int min = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int n = nums[i];
            int temp = max;
            max = Math.max(n, Math.max(n * max, n * min));
            min = Math.min(n, Math.min(n * min, n * temp));
            ans = Math.max(max, ans);
        }
        return ans;
    }
}