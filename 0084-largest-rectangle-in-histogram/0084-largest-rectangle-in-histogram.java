class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<Integer> stack = new Stack<>();
        int maxArea = 0; 
        int n = heights.length;

        for(int i = 0; i <=n; i++){
            while(!stack.isEmpty() && (i == n || heights[stack.peek()] > heights[i])){
                int h = heights[stack.pop()];
                int width;
                if(stack.isEmpty()){
                    width = i;
                }
                else{
                    width = i - stack.peek() - 1;
                }
                int area = h*width;
                maxArea = Math.max(area, maxArea);
            }
            stack.push(i);
        }
        return maxArea;
    }
}