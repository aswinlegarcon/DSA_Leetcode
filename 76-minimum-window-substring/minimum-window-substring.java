class Solution {
    public String minWindow(String s, String t) {
        int n = t.length();
        HashMap<Character,Integer> map = new HashMap<>();
        for(int i=0;i<n;i++)
        {
            map.put(t.charAt(i),map.getOrDefault(t.charAt(i),0)+1);
        }
        int m = s.length();
        int r = 0;
        int l = 0;
        String ans = "";
        int minLen = Integer.MAX_VALUE;
        HashMap<Character,Integer> newMap = new HashMap<>();
        while(r<m)
        {
            if(check(map,newMap))
            {
                int len = r-l;
                if(len<minLen)
                {
                    minLen = len;
                    ans = s.substring(l,r);
                }
                newMap.put(s.charAt(l),newMap.get(s.charAt(l))-1);
                l++;
                continue;
            }
            newMap.put(s.charAt(r),newMap.getOrDefault(s.charAt(r),0)+1);
            r++;
        }
        while(check(map,newMap) && l<m)
        {
            int len = r-l;
            if(len<minLen)
            {
                minLen = len;
                ans = s.substring(l,r);
            }
            newMap.put(s.charAt(l),newMap.get(s.charAt(l))-1);
            l++;
        }
        return ans;

    }

    private boolean check(HashMap<Character,Integer> map, HashMap<Character,Integer> newMap)
    {
        for(char key:map.keySet())
        {
            int required = map.get(key);
            int available = newMap.getOrDefault(key,0);
            if(available < required) return false;
        }
        return true;
    }
}