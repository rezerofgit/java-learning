class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        // 排序：让相同元素相邻，便于去重
        Arrays.sort(nums);
        backtrack(result, new ArrayList<>(), nums, 0);
        return result;
    }

    private void backtrack(List<List<Integer>> result, List<Integer> path,
                           int[] nums, int start) {
        // 每个节点都是一个合法子集
        result.add(new ArrayList<>(path));

        for (int i = start; i < nums.length; i++) {
            // 去重：同一层中，若当前元素与前一个相同，跳过
            if (i > start && nums[i] == nums[i - 1]) continue;

            path.add(nums[i]);                              // 做选择
            backtrack(result, path, nums, i + 1);           // 递归，从 i+1 开始
            path.remove(path.size() - 1);                   // 撤销选择
        }
    }
}