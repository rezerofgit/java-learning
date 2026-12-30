class Solution {
    public int numDecodings(String s) {
        int n = s.length();
        // dp[i] 表示 s 的前 i 个字符的解码方法数
        int[] dp = new int[n + 1];
        dp[0] = 1; // 空串有一种解码方式（作为基准）
        dp[1] = s.charAt(0) == '0' ? 0 : 1; // 首字符为 '0' 则无法解码

        for (int i = 2; i <= n; i++) {
            // 情况1：单独解码当前字符 s[i-1]
            int oneDigit = s.charAt(i - 1) - '0';
            if (oneDigit >= 1 && oneDigit <= 9) {
                dp[i] += dp[i - 1];
            }

            // 情况2：与前一个字符组合解码 s[i-2..i-1]
            int twoDigit = (s.charAt(i - 2) - '0') * 10 + oneDigit;
            if (twoDigit >= 10 && twoDigit <= 26) {
                dp[i] += dp[i - 2];
            }
        }
        return dp[n];
    }
}