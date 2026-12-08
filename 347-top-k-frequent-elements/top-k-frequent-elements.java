class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n = nums.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int num:nums)
        {
            map.put(num,map.getOrDefault(num,0) + 1);
        }
        List<Integer>[] hash = new ArrayList[n+1];
        for(int key:map.keySet())
        {
            if(map.get(key)==null) continue;
            int freq = map.get(key);
            if(hash[freq] == null) 
            {
                hash[freq] = new ArrayList<>();
            }
            hash[freq].add(key);
        }
        int[] ans = new int[k];
        int ind = 0;
        for(int i=hash.length-1;i>=0;i--)
        {
            if(hash[i]==null) continue;
            for(int num:hash[i])
            {
                ans[ind] = num;
                ind++;
                if(ind==k) return ans;
            }
        }
        return ans;
    }
}