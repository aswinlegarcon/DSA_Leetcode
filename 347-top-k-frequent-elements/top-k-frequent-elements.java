class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n = nums.length;
        HashMap<Integer,Integer> numToCnt = new HashMap<>();
        for(int num:nums)
        {
            numToCnt.put(num,numToCnt.getOrDefault(num,0)+1);
        }
        List<Integer>[] buckets = new ArrayList[n+1];
        for(int key:numToCnt.keySet())
        {
            int freq = numToCnt.get(key);
            if(buckets[freq]==null)
            {
                List<Integer> temp = new ArrayList<>();
                temp.add(key);
                buckets[freq] = temp; 
            }
            else
            {
                buckets[freq].add(key);
            }
        }
        int ind = 0;
        int[] ans = new int[k];
        for(int i=n;i>=0;i--)
        {
            if(buckets[i] != null)
            {
                for(int num:buckets[i])
                {
                    ans[ind] = num;
                    ind++;
                    if(ind==k) return ans;
                }
            }
        }
        return ans;
    }
}