class Solution {
    public void sortColors(int[] nums) {
        int low = 0;
        int mid = 0;
        int high = nums.length - 1;
        while (mid <= high) {
            int temp = nums[mid];
            if (temp == 0) {
                nums[mid] = nums[low];
                nums[low] = temp;
                low++;
                mid++;
            } else if (temp == 1) {
                mid++;
            } else {
                nums[mid] = nums[high];
                nums[high] = temp;
                high--;
            }
        }
    }
}