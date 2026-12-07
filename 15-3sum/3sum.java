class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        List<List<Integer>> triplets = new ArrayList<>();
        for(int i=0;i<n-1;i++)
        {
            if(i>0 && nums[i] == nums[i-1]) continue;
            int j = i+1;
            int k = n-1;
            int firstNum = nums[i];
            while(j<k)
            {
                int secondNum = nums[j];
                int thirdNum = nums[k];
                List<Integer> lst = new ArrayList<>();
                long sum = (long)firstNum + (long)secondNum + (long)thirdNum;
                if(sum == 0)
                {
                    lst.add(firstNum);
                    lst.add(secondNum);
                    lst.add(thirdNum);
                    triplets.add(lst);
                    k--;
                    j++;
                    while(j<k && nums[j] == nums[j-1]) j++;
                    while(k>j && nums[k] == nums[k+1]) k--;
                }
                else if(sum > 0) k--;
                else if(sum < 0) j++; 
            }
        }
        return triplets;
    }
}