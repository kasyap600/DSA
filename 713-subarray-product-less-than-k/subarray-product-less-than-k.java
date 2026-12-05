class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int n=nums.length;
        int l=0,r=0;
        int prod=1;
        int cnt=0;
        while(r<n){
            prod*=nums[r];
            while(l<=r && prod>=k){
                prod/=nums[l];
                l++;
            }
            cnt+=r-l+1;
            r++;
        }
        return cnt;
    }
}