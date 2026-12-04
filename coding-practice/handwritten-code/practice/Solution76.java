class Solution {
    public String minWindow(String s, String t) {
        if (s == null || s.length() == 0 || t == null || t.length() == 0) {
            return "";
        }

        // 目标字符频次表
        int[] need = new int[128];
        for (char c : t.toCharArray()) {
            need[c]++;
        }

        int[] window = new int[128]; // 当前窗口字符频次
        int left = 0, right = 0;
        int valid = 0;              // 已满足频次要求的字符种类数
        int needKinds = 0;          // 目标中不同字符的种类数
        for (int count : need) {
            if (count > 0) needKinds++;
        }

        int start = 0, minLen = Integer.MAX_VALUE;

        while (right < s.length()) {
            // 1. 右指针扩窗
            char c = s.charAt(right);
            right++;
            if (need[c] > 0) {
                window[c]++;
                if (window[c] == need[c]) {
                    valid++;
                }
            }

            // 2. 当窗口已覆盖 t 中所有字符，尝试收缩左边界
            while (valid == needKinds) {
                // 更新最小窗口
                if (right - left < minLen) {
                    start = left;
                    minLen = right - left;
                }

                char d = s.charAt(left);
                left++;
                if (need[d] > 0) {
                    if (window[d] == need[d]) {
                        valid--;
                    }
                    window[d]--;
                }
            }
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
    }
}