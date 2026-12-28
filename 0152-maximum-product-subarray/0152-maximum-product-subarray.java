class Solution {
    public int maxProduct(int[] nums) {
        int prod1 = 1, prod2 = 1;
        int n = nums.length;
        int max = Integer.MIN_VALUE;
        int j = n-1;
        for(int i = 0; i < n; i++){
            if(prod1 == 0){
                prod1 = 1;
            }
            if(prod2 == 0){
                prod2 = 1;
            }
            prod1 *= nums[i];
            prod2 *= nums[j];
            j--;
            max = Math.max(max, Math.max(prod1, prod2));
        }
        return max;
    }
}