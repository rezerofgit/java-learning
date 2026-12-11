class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(result, new ArrayList<>(), nums, 0);
        return result;
    }

    private void backtrack(List<List<Integer>> result, List<Integer> path,
                           int[] nums, int start) {
        // 每个节点都是一个合法的子集，直接加入结果
        result.add(new ArrayList<>(path));

        for (int i = start; i < nums.length; i++) {
            path.add(nums[i]);                             // 做选择
            backtrack(result, path, nums, i + 1);          // 递归，从 i+1 开始
            path.remove(path.size() - 1);                  // 撤销选择
        }
    }
}