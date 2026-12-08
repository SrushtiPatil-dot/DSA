class Solution {
    public int minimumAverageDifference(int[] nums) {
        int index = 0;
        long minDiff = Integer.MAX_VALUE;
        long leftSum = 0;
        long totalSum = 0;

        for(int num : nums){
            totalSum += num;
        }

        for(int i=0; i<nums.length; i++){
            leftSum += nums[i];

            long leftAvg = leftSum / (i+1);

            long rightSum = totalSum - leftSum;

            long rightAvg = 0;

            if(i != nums.length-1){
                rightAvg = rightSum / (nums.length - i -1);
            }

            long diff = Math.abs(leftAvg - rightAvg);

            if(diff < minDiff){
                minDiff = diff;
                index = i;
            }
        }
        return index;
    }
}