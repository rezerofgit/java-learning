class Solution {
    public void sortColors(int[] nums) {
        // 荷兰国旗问题：三指针
        int left = 0;              // 0 区间的右边界（下一个 0 应放的位置）
        int right = nums.length - 1; // 2 区间的左边界（下一个 2 应放的位置）
        int i = 0;                 // 当前遍历指针

        while (i <= right) {
            if (nums[i] == 0) {
                // 遇到 0，交换到左侧 0 区间
                swap(nums, i, left);
                left++;
                i++;
            } else if (nums[i] == 2) {
                // 遇到 2，交换到右侧 2 区间
                swap(nums, i, right);
                right--;
                // 注意：i 不前进，因为交换过来的元素还未检查
            } else {
                // 遇到 1，跳过
                i++;
            }
        }
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}