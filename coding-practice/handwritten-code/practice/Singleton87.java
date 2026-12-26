class Solution {
    // 记忆化：key 为 "i,j,len" 表示 s1[i..i+len) 与 s2[j..j+len) 是否互为扰乱字符串
    private Map<String, Boolean> memo = new HashMap<>();

    public boolean isScramble(String s1, String s2) {
        if (s1.length() != s2.length()) return false;
        return check(s1, s2, 0, 0, s1.length());
    }

    private boolean check(String s1, String s2, int i, int j, int len) {
        String key = i + "," + j + "," + len;
        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        // 长度 1：直接比较字符
        if (len == 1) {
            boolean res = s1.charAt(i) == s2.charAt(j);
            memo.put(key, res);
            return res;
        }

        // 剪枝：若两段字符的字符频次不同，必然不互为扰乱字符串
        if (!isSameCharSet(s1, s2, i, j, len)) {
            memo.put(key, false);
            return false;
        }

        // 枚举分割点
        for (int k = 1; k < len; k++) {
            // 情况 1：不交换左右子串
            if (check(s1, s2, i, j, k) && check(s1, s2, i + k, j + k, len - k)) {
                memo.put(key, true);
                return true;
            }
            // 情况 2：交换左右子串
            if (check(s1, s2, i, j + len - k, k) && check(s1, s2, i + k, j, len - k)) {
                memo.put(key, true);
                return true;
            }
        }

        memo.put(key, false);
        return false;
    }

    // 判断两段是否包含相同的字符集合（频次一致）
    private boolean isSameCharSet(String s1, String s2, int i, int j, int len) {
        int[] count = new int[26];
        for (int k = 0; k < len; k++) {
            count[s1.charAt(i + k) - 'a']++;
            count[s2.charAt(j + k) - 'a']--;
        }
        for (int c : count) {
            if (c != 0) return false;
        }
        return true;
    }
}