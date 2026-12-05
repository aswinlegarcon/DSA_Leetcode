class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> prefMap = new HashMap<>();
        int sum = 0;
        prefMap.put(sum,1);
        int cnt = 0;
        for(int num:nums)
        {
            sum += num;
            if(prefMap.containsKey(sum-k)) cnt += prefMap.get(sum-k);
            prefMap.put(sum,prefMap.getOrDefault(sum,0)+1);
        }
        return cnt;
    }
}