class Solution {
    public int maximizeSum(int[] nums, int k) {
        int max = Integer.MIN_VALUE;

        for(int num : nums){
            max = Math.max(max, num);
        }

        int maxSum = max;
        for(int i=1; i<k; i++){
            int curr = max + i;
            maxSum += curr;
        }

        return maxSum;
    }
}