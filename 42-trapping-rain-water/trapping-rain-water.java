class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int leftMax = -1;
        int rightMax = -1;
        
        int total = 0;
        int l = 0;
        int r = n-1;
        while(l<r)
        {
            if(height[l]<height[r])
            {
                leftMax = Math.max(height[l],leftMax);
                total += leftMax - height[l];
                l++;
            }
            else{
                rightMax = Math.max(height[r],rightMax);
                total += rightMax - height[r];
                r--;
            }
            
        }
        return total;
    }
}