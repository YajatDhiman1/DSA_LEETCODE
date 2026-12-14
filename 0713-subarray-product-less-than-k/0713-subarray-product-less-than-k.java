
class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        if(k <= 1) return 0;
        int left = 0, mul = 1, cnt = 0;

        for(int right = 0; right < nums.length; right++) {
            mul *= nums[right];
            while(mul >= k) {
                mul /= nums[left];
                left++;
            }
            cnt += right - left + 1;
        }

        return cnt;
    }
}
