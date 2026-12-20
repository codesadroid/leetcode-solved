class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int leftSum = 0, rightSum = 0, maxSum = 0;
        for(int i = 0; i < k; i++){
            leftSum = leftSum + cardPoints[i];
        }

        maxSum = leftSum;

        int n = cardPoints.length;
        int rightIndex = n-1;

        for(int i = k-1; i >= 0; i--){
            leftSum = leftSum - cardPoints[i];
            rightSum = rightSum + cardPoints[rightIndex];
            rightIndex--;

            maxSum = Math.max(leftSum + rightSum, maxSum);
        }
        return maxSum;
    }
}