public int maxPathSum(TreeNode root) {
    int[] maxSum = new int[] { Integer.MIN_VALUE };
    maxPathSumHelper(root, maxSum);
    return maxSum[0];
}

private int maxPathSumHelper(TreeNode node, int[] maxSum) {
    if (node == null)
        return 0;

    int leftSum = Math.max(0, maxPathSumHelper(node.left, maxSum));
    int rightSum = Math.max(0, maxPathSumHelper(node.right, maxSum));

    int currentMax = node.val + leftSum + rightSum;
    maxSum[0] = Math.max(maxSum[0], currentMax);

    return node.val + Math.max(leftSum, rightSum);
}
