class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1 , high = 0;
        for(int n : piles){
            high = Math.max(high,n);
        }
        while( low < high ){
            int mid = low + (high - low)/2;
            if( canEat(piles,h,mid) ){
                high = mid;
            }else{
                low = mid+1;
            }
        }
        return low;
    }
    private boolean canEat(int[] piles , int h, int k){
        int hours = 0 ; 
        for( int n : piles ){
            int temp = (n + (k-1) ) / k;
            hours += temp;
        }
        return hours <= h ; 
    }
}