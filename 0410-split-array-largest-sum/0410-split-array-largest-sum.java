class Solution {
    public int splitArray(int[] nums, int k) {
        // minimum sum = highest element
        // max sum = sum of all elements
        int low = 0, high = 0;
        for (int n : nums) {
            low = Math.max(low, n);
            high += n;
        }
        while(low < high ){
            int mid = low + (high - low)/2;
            if( canSplit(nums,k,mid) ){
                high = mid;
            }else{
                low = mid+1;
            }
        }
        return low;
    }
    private boolean canSplit(int[] nums, int k, int max){
        int count=1;
        int sum = 0;
        for( int n : nums){
            sum += n;
            if(sum > max){
                count++;
                sum = n;
            }
        }
        return count <= k ;
    }
}