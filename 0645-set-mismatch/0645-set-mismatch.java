class Solution {
    public int[] findErrorNums(int[] nums) {
        int n = nums.length;
        long actualSum = 0;
        long actualSquareSum = 0;

        for(int num : nums){
            actualSum += num;
            actualSquareSum += (long) num*num;
        }

        long expectedSum = (long) n * (n + 1) / 2;
        long expectedSquareSum = (long) n * (n + 1) * (2L * n + 1) / 6;

        // duplicate - missing
        long diff = actualSum - expectedSum;

        // duplicate + missing
        long sum = (actualSquareSum - expectedSquareSum) / diff;

        int duplicate = (int) ((diff + sum) / 2);
        int missing = (int) ((sum - diff) / 2);

        return new int[]{duplicate, missing};
    }
}