class Solution {
    public int minimumBuckets(String hamsters) {
        char[] a = hamsters.toCharArray();
        int n = a.length;
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (a[i] != 'H')
                continue;

            if (i > 0 && a[i - 1] == 'B')
                continue;

            if (i + 1 < n && a[i + 1] == '.') {
                count++;
                a[i + 1] = 'B';
            } else if ( i-1 >= 0 && a[i - 1] == '.') {
                count++;
                a[i - 1] = 'B';
            } else {
                return -1;
            }
        }
        return count;
    }
}