class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> result = new ArrayList<>();
        // 剪枝：长度不在 4~12 之间不可能构成合法 IP
        if (s.length() < 4 || s.length() > 12) {
            return result;
        }
        backtrack(result, new ArrayList<>(), s, 0);
        return result;
    }

    private void backtrack(List<String> result, List<String> path,
                           String s, int start) {
        // 已选出 4 段：若正好用完字符串，加入结果
        if (path.size() == 4) {
            if (start == s.length()) {
                result.add(String.join(".", path));
            }
            return;
        }

        // 每段长度 1~3，且不能超出剩余字符范围
        for (int len = 1; len <= 3 && start + len <= s.length(); len++) {
            // 剩余字符不足以填满剩余段时剪枝（每段至少 1 个字符）
            if (s.length() - (start + len) < (3 - path.size())) break;

            String segment = s.substring(start, start + len);

            // 不能有前导 0（除非段本身就是 "0"）
            if (segment.length() > 1 && segment.charAt(0) == '0') break;

            // 段值不能超过 255
            if (Integer.parseInt(segment) > 255) break;

            path.add(segment);
            backtrack(result, path, s, start + len);
            path.remove(path.size() - 1);
        }
    }
}