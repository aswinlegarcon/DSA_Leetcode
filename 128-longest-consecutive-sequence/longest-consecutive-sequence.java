class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int num:nums){
            set.add(num);
        }
        int maxLen = 0;
        for(int num:set)
        {
            if(set.contains(num-1)) continue;
            int len = 1;
            int temp = num;
            while(set.contains(temp+1))
            {
                len++;
                temp++;
            }
            maxLen = Math.max(len,maxLen);
        }
        return maxLen;
    }
}