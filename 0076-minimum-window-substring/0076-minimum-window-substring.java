class Solution {
    public String minWindow(String s, String t) {
        int l = 0 ; 
        int[] need = new int[128];
        int required = t.length();

        int start = 0;
        int min =Integer.MAX_VALUE;

        for( int i = 0 ; i<t.length() ; i++ ){
            need[t.charAt(i)]++;
        }
        for( int r = 0 ; r < s.length() ; r++ ){
            char ch = s.charAt(r);
            if( need[ch] > 0  ){
                required--;
            }
            need[ch]--;
            while(required == 0){  //condition fullfilled, now shrink it
                if( (r-l+1) < min ){
                    start = l;
                    min = r-l+1;
                }
                char left = s.charAt(l);
                need[left]++;
                if(need[left] > 0){ // it is required
                    required++;
                }
                l++;
            }
        }
        return min == Integer.MAX_VALUE ? "" : s.substring(start, start+min);

    }
}