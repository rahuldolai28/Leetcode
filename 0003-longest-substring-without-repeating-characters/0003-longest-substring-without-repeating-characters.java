class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        int max = 0;
        int l = 0;
        for (int r = 0; r < s.length(); r++) {
            char ch = s.charAt(r);
            if (map.containsKey(ch) && map.get(ch) >= l) {
                l = map.get(ch) + 1;
                map.remove(ch);
            }
            // while(map.containsKey(ch)){
            //     map.remove(s.charAt(l));
            //     l++;
            // }
            map.put(ch, r);
            int len = r - l + 1;
            max = Math.max(len, max);
        }
        return max;

    }
}