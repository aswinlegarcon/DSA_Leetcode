class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] prefixProd = new int[n];
        int[] suffixProd = new int[n];
        prefixProd[0] = nums[0];
        suffixProd[n-1] = nums[n-1];
        for(int i=1;i<n;i++)
        {
            prefixProd[i] = prefixProd[i-1] * nums[i];
        }
        for(int i=n-2;i>=0;i--)
        {
            suffixProd[i] = suffixProd[i+1] * nums[i];
        } 
        int[] ans = new int[n];
        for(int i=0;i<n;i++)
        {
            int left = i==0 ? 1 : prefixProd[i-1];
            int right = i==n-1 ? 1 : suffixProd[i+1];
            ans[i] = left*right;
        }
        return ans;
    }
}