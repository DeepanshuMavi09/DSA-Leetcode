class Solution {
    public int numTrees(int n) {
        if (n <= 0) {
            return 0;
        }

        // dp[k] = number of structurally unique BSTs that can be formed with k distinct nodes
        int[] dp = new int[n + 1];
        dp[0] = 1; // 1 way to form an empty tree (null)
        dp[1] = 1; // 1 way to form a single-node tree

        // Compute answer for total node counts j from 2 up to n
        for (int j = 2; j <= n; j++) {
            // Try each possible root position i (1-based) within j nodes
            for (int i = 1; i <= j; i++) {
                int leftCount = i - 1;
                int rightCount = j - i;
                dp[j] += dp[leftCount] * dp[rightCount];
            }
        }

        return dp[n];
    }
}