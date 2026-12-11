class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int ptr=0, max=0, count=0;
        while(ptr < nums.length){
            if(nums[ptr] == 1){
                count++;
            }else{
                max = Math.max(max,count);
                count=0;
            }
            ptr++;
        }
        max = Math.max(max,count);
        return max;
    }
}