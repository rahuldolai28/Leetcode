class Solution {
    public int characterReplacement(String s, int k) {
        int l = 0;
        int[] freq = new int[26];
        int maxFreq = 0;
        int max = 0;
        for (int r = 0; r < s.length(); r++) {
            char ch = s.charAt(r);
            freq[ch - 'A']++;
            maxFreq = Math.max(freq[ch - 'A'], maxFreq);

            // window invalid case
            if ((r - l + 1) > k + maxFreq) {
                freq[s.charAt(l) - 'A']--;
                l++;
            }
            max = Math.max(max, (r - l + 1));
        }
        return max;
    }
}