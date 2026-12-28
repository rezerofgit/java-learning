class Solution {
    public List<Integer> grayCode(int n) {
        List<Integer> result = new ArrayList<>();
        result.add(0); // 初始只有 0

        // 逐位构造：第 i 位时，在已有序列前面加 1<<i 的镜像
        for (int i = 0; i < n; i++) {
            int size = result.size();
            int mask = 1 << i;
            // 逆序遍历已有序列，每个元素加上 mask 后追加
            for (int j = size - 1; j >= 0; j--) {
                result.add(result.get(j) | mask);
            }
        }
        return result;
    }
}