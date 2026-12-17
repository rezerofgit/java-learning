class Solution {
    public int removeDuplicates(int[] nums) {
        // 每个元素最多保留两次，因此前两个元素一定可以保留
        if (nums.length <= 2) {
            return nums.length;
        }

        int slow = 2; // 已保留部分的长度，也指向下一个待写入位置

        for (int fast = 2; fast < nums.length; fast++) {
            // 若当前元素与前两个保留元素都不同，说明它最多是第二次出现
            if (nums[fast] != nums[slow - 2]) {
                nums[slow] = nums[fast];
                slow++;
            }
        }
        return slow;
    }
}