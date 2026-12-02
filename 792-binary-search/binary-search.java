class Solution {
    public int search(int[] nums, int target) 
    {
        
       return helpSearch(nums,target,0,nums.length-1);
    }
    public int helpSearch(int nums[],int target,int low,int high)
    {
        int ans = -1;
        while(low<=high)
        {
            int mid = (low+high)/2;
            if(nums[mid]==target) return mid;
            if(nums[mid]>target) high = mid-1;
            else low = mid+1;
        }
        return ans;
    }
}