class Solution {
    public int maxScore(int[] cardPoints, int k) {
        // Trick : Maxsum = total sum - minimum sum of n-k middle elements
        int n = cardPoints.length;
        int totalSum = 0;
        for (int p : cardPoints) {
            totalSum += p;
        }
        if (k == n) {
            return totalSum;
        }

        int sum = 0;
        for (int i = 0; i < n - k; i++) {
            sum += cardPoints[i];
        }
        int min = sum;
        for (int i = n - k; i < n; i++) {
            sum = sum + cardPoints[i] - cardPoints[i - (n - k)];
            min = Math.min(sum, min);
        }
        return (totalSum - min);
    }
}