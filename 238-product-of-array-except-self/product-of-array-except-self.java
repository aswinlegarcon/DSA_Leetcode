class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        int pref = 1;
        for(int i=0;i<n;i++)
        {
            ans[i] = pref;
            pref = pref*nums[i];
        }
        int suf = nums[n-1];
        for(int i=n-2;i>=0;i--)
        {
            ans[i] = ans[i] * suf;
            suf = suf*nums[i];
        }
        return ans;
        
    }
}