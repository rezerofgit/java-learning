class Solution {
    public String simplifyPath(String path) {
        // 用栈存储规范化后的目录名
        Deque<String> stack = new ArrayDeque<>();

        // 按 "/" 分割路径（注意 split 的正则需处理连续的 /）
        for (String part : path.split("/")) {
            if (part.isEmpty() || part.equals(".")) {
                continue; // 空串（连续 /）或当前目录 "."，忽略
            } else if (part.equals("..")) {
                if (!stack.isEmpty()) {
                    stack.pollLast(); // 返回上级目录，弹出栈顶
                }
            } else {
                stack.addLast(part); // 普通目录名，入栈
            }
        }

        // 拼接规范路径
        StringBuilder sb = new StringBuilder();
        for (String dir : stack) {
            sb.append('/').append(dir);
        }
        return sb.length() == 0 ? "/" : sb.toString();
    }
}