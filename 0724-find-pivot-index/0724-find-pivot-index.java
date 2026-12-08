class Solution {
    public int pivotIndex(int[] nums) {
        long leftSum = 0;
        long totalSum = 0;
        int leftMost = 0;

        for(int num: nums){
            totalSum += num;
        }

        for(int i =0; i<nums.length; i++){
            long rightSum = totalSum - leftSum - nums[i];

            if(leftSum == rightSum){
                return i;
            }

            leftSum += nums[i];
        }
        
        return -1;
    }
}