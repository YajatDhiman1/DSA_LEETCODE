class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        ArrayList<List<Integer>> ll =  new ArrayList<List<Integer>>();
        Arrays.sort(nums);
        for(int i=0; i<nums.length-2; i++){
            if(i > 0 && nums[i] == nums[i-1]){
                continue;
            }
            int left = i+1;
            int right = nums.length-1;
            while(left < right){
                if(nums[i] + nums[left] + nums[right] == 0){
                    ArrayList<Integer> w = new ArrayList<>();
                    w.add(nums[i]);
                    w.add(nums[left]);
                    w.add(nums[right]);
                    ll.add(w);
                    left++;
                    right--;
                    while(left < right && nums[left] == nums[left-1]){
                        left++;
                    }
                    while(left < right && nums[right] == nums[right+1]){
                        right--;
                    }
                }else if(nums[i] + nums[left] + nums[right] < 0){
                    left++;
                }else if(nums[i] + nums[left] + nums[right] > 0){
                    right--;
                }
            }
        }
        return ll;
    }
}