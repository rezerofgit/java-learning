class Solution {
    public int climbStairs(int n) {
        // 本质是斐波那契数列：f(n) = f(n-1) + f(n-2)
        if (n <= 2) return n;

        int prev2 = 1; // f(1)
        int prev1 = 2; // f(2)
        int current = 0;

        // 从第 3 阶开始递推
        for (int i = 3; i <= n; i++) {
            current = prev1 + prev2; // f(i) = f(i-1) + f(i-2)
            prev2 = prev1;
            prev1 = current;
        }
        return prev1;
    }
}