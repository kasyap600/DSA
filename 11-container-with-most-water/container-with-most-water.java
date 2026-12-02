class Solution {
    public int maxArea(int[] height) {
        int n=height.length;
        int l=0,r=n-1;
        int maxi=Integer.MIN_VALUE;
        while(l<=r){
            int area=(r-l) * Math.min(height[l],height[r]);
            maxi=Math.max(maxi,area);
            if(height[l]<height[r]){
                l++;
            }
            else r--;
        }
        return maxi;
    }
}