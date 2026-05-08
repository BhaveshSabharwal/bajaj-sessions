public int largestRectangleArea(int[] heights) {
    if (heights == null || heights.length == 0)
        return 0;

    Stack<Integer> stack = new Stack<>();
    int maxArea = 0;
    int index = 0;

    while (index < heights.length) {
        if (stack.isEmpty() || heights[index] >= heights[stack.peek()]) {
            stack.push(index);
            index++;
        } else {
            int top = stack.pop();
            int width = stack.isEmpty() ? index : index - stack.peek() - 1;
            int area = heights[top] * width;
            maxArea = Math.max(maxArea, area);
        }
    }

    while (!stack.isEmpty()) {
        int top = stack.pop();
        int width = stack.isEmpty() ? index : index - stack.peek() - 1;
        int area = heights[top] * width;
        maxArea = Math.max(maxArea, area);
    }

    return maxArea;
}
