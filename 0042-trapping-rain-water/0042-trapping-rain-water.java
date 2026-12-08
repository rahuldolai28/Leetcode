class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int left[] = new int[n];
        int right[] = new int[n];
        for (int i = 0; i < n; i++) {
            if (i == 0) {
                left[i] = 0;
                right[n - 1 - i] = 0;
            } else {
                left[i] = Math.max(left[i - 1], height[i - 1]);
                right[n - 1 - i] = Math.max(right[n - i], height[n - i]);
            }
        }
        int sum = 0;
        for (int i = 0; i < n; i++) {
            if (height[i] < left[i] && height[i] < right[i]) {
                sum = sum + Math.min(left[i], right[i]) - height[i];
            }
        }
        return sum;
    }
}