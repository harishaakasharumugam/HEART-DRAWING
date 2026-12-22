class Solution {
    public int minDistance(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();

        // dp[j] = min edits to convert word1[0..i-1] to word2[0..j-1]
        int[] dp = new int[n + 1];
        for (int j = 0; j <= n; j++) {
            dp[j] = j;
        }

        for (int i = 1; i <= m; i++) {
            int prevDiag = dp[0]; // dp[i-1][j-1]
            dp[0] = i;            // deleting all i chars of word1

            for (int j = 1; j <= n; j++) {
                int temp = dp[j]; // save dp[i-1][j] before overwriting

                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[j] = prevDiag;
                } else {
                    int replace = prevDiag; // replace char
                    int delete = dp[j];       // delete from word1
                    int insert = dp[j - 1];   // insert into word1
                    dp[j] = 1 + Math.min(replace, Math.min(delete, insert));
                }

                prevDiag = temp;
            }
        }

        return dp[n];
    }
}