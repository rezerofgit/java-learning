class Solution {
    public int minDistance(String word1, String word2) {
        int m = word1.length(), n = word2.length();
        // dp[i][j] 表示 word1 前 i 个字符转换为 word2 前 j 个字符所需的最少操作数
        int[][] dp = new int[m + 1][n + 1];

        // 初始化：word1 前 i 个字符转为空串，需要删除 i 次
        for (int i = 0; i <= m; i++) {
            dp[i][0] = i;
        }
        // 初始化：空串转为 word2 前 j 个字符，需要插入 j 次
        for (int j = 0; j <= n; j++) {
            dp[0][j] = j;
        }

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    // 字符相同，无需操作，继承左上角
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    // 取三种操作的最小值 + 1
                    // dp[i-1][j]   删除
                    // dp[i][j-1]   插入
                    // dp[i-1][j-1] 替换
                    dp[i][j] = 1 + Math.min(dp[i - 1][j - 1],
                                   Math.min(dp[i - 1][j], dp[i][j - 1]));
                }
            }
        }
        return dp[m][n];
    }
}