class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int ans = 0;
        for (int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }
        for (int num : set) {
            int count = 1;
            if (!set.contains(num - 1)) {
                while (set.contains(num + 1)) {
                    count++;
                    num++;
                }
            }
            ans = Math.max(count, ans);
        }
        return ans;
    }
}