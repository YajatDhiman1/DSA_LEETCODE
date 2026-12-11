class Solution {
    public int longestOnes(int[] nums, int k) {
        int start = 0;
        int end = 0;
        int numOfZero = 0;
        int maxLen = 0;

        while(end < nums.length){
            if(nums[end] == 0) {
                numOfZero++;
            }
            end++;
            if(numOfZero > k){
                if(nums[start] == 0){
                    numOfZero--;
                }
                start++;
            }
            maxLen = Math.max(maxLen,end-start);
        }
        return maxLen;
    }
}