class Solution {
    public int hIndex(int[] citations) {
        int low = 1;
        int high = citations.length;
        int ans = 0;

        while(low<=high){
            int mid = low + (high-low)/2;
            if(canCite(citations,mid)){
                low = mid+1;
                ans = mid;
            }else{
                high = mid - 1;
            }
        }
        return ans;
    }
    private boolean canCite(int[] citations, int m){
        int count = 0;
        for(int c : citations){
            if(c >= m){
                if(++count >= m) return true;
            }
        }
        return count >= m ;
    }
}