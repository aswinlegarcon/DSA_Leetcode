class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        int size = p.length();
        int[] hash = new int[26];
        for(int i=0;i<size;i++)
        {
            hash[p.charAt(i)-'a']++;
        }
        int n = s.length();
        List<Integer> ans = new ArrayList<>();
        int l = 0;
        int r = 0;
        int[] newHash = new int[26];
        while(r<n)
        {
            newHash[s.charAt(r)-'a']++;
            if(r-l+1 > size)
            {
                newHash[s.charAt(l)-'a']--;
                l++;
            }
            if(r-l+1 == size)
            {    
                if(Arrays.equals(hash,newHash)) ans.add(l);
            }
            r++;
        }
        return ans;
    }
}