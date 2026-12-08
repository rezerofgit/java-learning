class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(result, new ArrayList<>(), n, k, 1);
        return result;
    }

    private void backtrack(List<List<Integer>> result, List<Integer> path,
                           int n, int k, int start) {
        // 剪枝：即使把 [start, n] 的所有剩余数字都选上，也凑不满 k 个
        if (path.size() + (n - start + 1) < k) {
            return;
        }

        // 终止条件：已选够 k 个数字
        if (path.size() == k) {
            result.add(new ArrayList<>(path));
            return;
        }

        for (int i = start; i <= n; i++) {
            path.add(i);                              // 做选择
            backtrack(result, path, n, k, i + 1);     // 递归，下一层从 i+1 开始（避免重复组合）
            path.remove(path.size() - 1);             // 撤销选择
        }
    }
}