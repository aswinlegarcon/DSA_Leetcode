class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        int n = strs.length;
        HashMap<String,List<String>> map = new HashMap<>();
        for(int i=0;i<n;i++)
        {
            char[] arr = strs[i].toCharArray();
            int[] hash = new int[26];
            for(char c:arr)
            {
                hash[c-'a']++;
            }
            StringBuilder key = new StringBuilder();
            for(int cnt:hash)
            {
                key.append(cnt + "*");
            }
            map.computeIfAbsent(key.toString(),x -> new ArrayList<>()).add(strs[i]);
        }
        List<List<String>> ans = new ArrayList<>();
        for(String key:map.keySet())
        {
            ans.add(map.get(key));
        }
        return ans;


    }
}