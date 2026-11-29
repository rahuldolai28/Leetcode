class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        if (bloomDay.length < (m * k))
            return -1;

        int low = 1, high = 0;
        int ans = -1;
        for (int b : bloomDay)
            high = Math.max(b, high);

        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (canBloom(bloomDay, m, k, mid)) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }

    private boolean canBloom(int[] bloomDay, int m, int k, int d){
        int fCount = 0 ;
        int bCount = 0 ;
        for (int b : bloomDay ){
            if(b <= d ){
                fCount++;
            }else{
                fCount = 0 ;
            }
            if(fCount >= k ){
                fCount = 0 ;
                bCount++;
            }
        }
        return bCount >= m;
    }
}