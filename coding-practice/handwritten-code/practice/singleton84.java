class Solution {
    public int largestRectangleArea(int[] heights) {
        // 单调递增栈，存储柱子的下标
        Deque<Integer> stack = new ArrayDeque<>();
        int maxArea = 0;
        int n = heights.length;

        // 在末尾追加一个高度为 0 的哨兵，确保栈中所有柱子最终都能被弹出计算
        for (int i = 0; i <= n; i++) {
            int curHeight = (i == n) ? 0 : heights[i];

            // 当前柱子比栈顶柱子矮，说明栈顶柱子的右边界已确定，弹出计算
            while (!stack.isEmpty() && heights[stack.peek()] > curHeight) {
                int height = heights[stack.pop()];
                // 左边界：弹出后栈顶的下标 + 1；若栈为空，则左边界为 0
                int left = stack.isEmpty() ? 0 : stack.peek() + 1;
                int width = i - left;
                maxArea = Math.max(maxArea, height * width);
            }
            stack.push(i);
        }
        return maxArea;
    }
}