class Solution {
    public List<Integer> majorityElement(int[] nums) {
        ArrayList<Integer> ans = new ArrayList<>();
        int threshold = nums.length / 3;
        int c1 = 0, c2 = 0, count1 = 0, count2 = 0;
        for (int n : nums) {
            if (n == c1) {
                count1++;
            } else if (n == c2) {
                count2++;
            } else if (count1 == 0) {
                c1 = n;
                count1 = 1;
            } else if (count2 == 0) {
                c2 = n;
                count2 = 1;
            } else {
                count1--;
                count2--;
            }
        }
        count1 = 0;
        count2 = 0;
        for (int n : nums) {
            if (c1 == n)
                count1++;
            else if (c2 == n)
                count2++;
        }
        if (count1 > threshold)
            ans.add(c1);
        if (count2 > threshold)
            ans.add(c2);

        return ans;

    }
}