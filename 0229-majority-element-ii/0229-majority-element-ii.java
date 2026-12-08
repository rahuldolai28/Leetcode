class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        // extended boyer moore voting algorithm
        int threshold = nums.length / 3;
        int c1 = nums[0];
        int c2 = 0;
        int count1 = 0, count2 = 0;
        for (int n : nums) {
            if (n == c1) {
                count1++;
            } else if (n == c2) {
                count2++;
            } else if (count1 == 0) {
                c1 = n;
                count1++;
            } else if (count2 == 0) {
                c2 = n;
                count2++;
            } else {
                count1--;
                count2--;
            }
        }
        count1 = 0;
        count2 = 0;
        for (int n : nums) {
            if (n == c1) {
                count1++;
            } else if (n == c2) {
                count2++;
            }
        }
        if (count1 > threshold) {
            ans.add(c1);
        }
        if (count2 > threshold) {
            ans.add(c2);
        }
        return ans;
    }
}