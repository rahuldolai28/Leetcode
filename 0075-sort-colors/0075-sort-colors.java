class Solution {
    public void sortColors(int[] nums) {
        int left = 0 ; 
        int right = nums.length -1 ;
        for( int i = 0 ; i<nums.length && i <= right ; i++ ){
            int n = nums[i];
            if( n == 0 ){
                int temp = nums[left];
                nums[left] = nums[i];
                nums[i] = temp;
                left++;
            }else if( n == 2 ){
                int temp = nums[right];
                nums[right] = nums[i];
                nums[i] = temp;
                right--;
                i--;
            }
        }
    }
}