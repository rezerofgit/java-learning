class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        // 三指针：从后向前填充，避免覆盖 nums1 中尚未处理的元素
        int i = m - 1;       // nums1 有效部分的末尾
        int j = n - 1;       // nums2 的末尾
        int k = m + n - 1;   // 合并后数组的末尾

        while (j >= 0) {
            // nums1 已耗尽，或 nums2 当前元素更大，取 nums2
            if (i < 0 || nums2[j] > nums1[i]) {
                nums1[k--] = nums2[j--];
            } else {
                nums1[k--] = nums1[i--];
            }
        }
    }
}