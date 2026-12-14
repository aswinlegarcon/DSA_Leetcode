class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        int m = p.length();
        int[] pHash = new int[26];
        for(int i=0;i<m;i++)
        {
            pHash[p.charAt(i)-'a']++;
        }
        int[] sHash = new int[26];
        int n = s.length();
        int l = 0;
        int r = 0;
        List<Integer> ans = new ArrayList<>();
        while(r<n)
        {
            char c = s.charAt(r);
            sHash[c-'a']++;
            if(l<r && r-l+1 > m)
            {
                sHash[s.charAt(l)-'a']--;
                l++;
            }
            if(Arrays.equals(pHash,sHash))
            {
                ans.add(l);
            }
            r++;
        }
        return ans;
    }
}