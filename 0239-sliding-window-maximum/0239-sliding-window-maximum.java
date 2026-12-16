class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> dq = new ArrayDeque<>();
        int n=nums.length;
        int ans[]=new int[n-k+1];

        for(int right = 0; right < n; right++){
            //this checks and remove whether the greatest element is in the window
            if(!dq.isEmpty() && dq.peekFirst() <= right - k){
                dq.pollFirst();
            }

            //now remove the nos less then current no
            while(!dq.isEmpty() && nums[dq.peekLast()] < nums[right]){
                dq.pollLast();
            }

            //add the one that removed smaller or if it itself is smaller 
            dq.offerLast(right);

            if(right >= k-1){
                ans[right-k+1] = nums[dq.peekFirst()];
            }
        }

        return ans;
    }
}