class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1, high =0;
        int ans = 0;

        for(int p : piles) high = Math.max(p,high);

        while(low<=high){
            int mid = low + (high-low)/2;

            if(canFinish(piles,h,mid)){
                ans = mid;
                high = mid-1;
            }else{
                low = mid+1;
            }
        }
        return ans;
    }

    private boolean canFinish(int[] piles, int h,int k){
        long hours = 0;
        for(int p : piles){
            hours += ((long)p + k - 1) / k ;  // need ceil(p/k);
        }
        return hours <= h;
    }
}