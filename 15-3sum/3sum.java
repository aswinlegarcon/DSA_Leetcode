class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        HashSet<List<Integer>> triplets = new HashSet<>();
        for(int i=0;i<n;i++)
        {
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
                }
                if(sum > 0) k--;
                else if(sum <= 0) j++; 
            }
        }
        return new ArrayList<>(triplets);
    }
}