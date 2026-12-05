class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n = nums.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<n;i++)
        {
            int num = nums[i];
            map.put(num,map.getOrDefault(num,0)+1);
        }
        TreeMap<Integer,Integer> sortedMap = new TreeMap<>((a,b)->{
            int diff = Integer.compare(map.get(b),map.get(a));
            if(diff==0) return Integer.compare(b,a);
            return diff;
        });
        sortedMap.putAll(map);
        int i = 0;
        int[] ans = new int[k];
        for(int key:sortedMap.keySet())
        {
            if(i==k) break;
            ans[i] = key;
            i++;
        }   
        return ans;
    }
}