class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int e1 = m-1;
        int e2 = n-1;
        int e = m+n-1;
        while( e1 >= 0 && e2 >=0 ){
            if( nums1[e1] > nums2[e2] ){
                nums1[e] = nums1[e1];
                e1--;
            }else{
                  nums1[e] = nums2[e2];
                e2--;
            }
            e--;
        }
        while(e2 >= 0 ){
            nums1[e] = nums2[e2];
            e--;
            e2--;
        }
    }
}