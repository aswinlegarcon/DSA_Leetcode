class Solution {
    public List<List<String>> groupAnagrams(String[] strs){
        int n = strs.length;
        HashMap<String,List<String>> map = new HashMap<>();
        for(int i=0;i<n;i++)
        {
            char[] currentStr = strs[i].toCharArray();
            Arrays.sort(currentStr);
            String sortedStr = new String(currentStr);
            if(map.containsKey(sortedStr)){
                map.get(sortedStr).add(strs[i]);
            }
            else
            {
                List<String> tempLst = new ArrayList<>();
                tempLst.add(strs[i]);
                map.put(sortedStr,tempLst);
            }
            
        }

        List<List<String>> ans = new ArrayList<>();
        for(List<String> lst : map.values())
        {
            ans.add(lst);
        }
        return ans;

    }
}