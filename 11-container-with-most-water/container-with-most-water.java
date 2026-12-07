class Solution {
    public int maxArea(int[] height) {
        int n = height.length;
        int l = 0;
        int r = n-1;
        int maxArea = 0;
        while(l<r)
        {
            int min = Math.min(height[l],height[r]);
            int area = min * (r-l);
            maxArea = Math.max(maxArea,area);
            if(height[l] >= height[r]) r--;
            else if(height[l] < height[r]) l++;
        }
        return maxArea;
    }
}