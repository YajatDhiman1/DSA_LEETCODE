class Solution {
    public int maxArea(int[] height) {
        int length=0;
        int breadth=height.length-1;
        int a=0;
        int l=0, r=height.length-1;
        int max=0;
        while(l < r){
            if(height[l] < height[r]){
                length = height[l];
                a=length * breadth;
                max = Math.max(max, a);
                l++;
            }else{
                length = height[r];
                a=length * breadth;
                max = Math.max(max, a);
                r--;
            }
            breadth--;
        }
        return max;
    }
}