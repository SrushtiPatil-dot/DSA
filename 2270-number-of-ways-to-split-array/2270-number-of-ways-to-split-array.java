class Solution {
    public int waysToSplitArray(int[] nums) {
        int split = 0;
        long leftSum = 0;
        long totalSum = 0;

        for(int num:nums){
            totalSum += num;
        }

        for(int i=0; i<nums.length-1; i++){
            leftSum += nums[i];
            long rightSum = totalSum - leftSum;

            if(leftSum >= rightSum){
                split++;
            } 
        }
        return split;
    }
}