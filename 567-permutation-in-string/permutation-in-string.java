class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int size = s1.length();
        int[] hash = new int[26];
        for(int i=0;i<size;i++)
        {
            hash[s1.charAt(i)-'a']++;
        }
        int l = 0;
        int r = 0;
        int n = s2.length();
        int[] newHash = new int[26];
        while(r<n)
        {
            newHash[s2.charAt(r)-'a']++;
            if(r-l+1>size)
            {
                newHash[s2.charAt(l)-'a']--;
                l++;
            }
            if(r-l+1==size)
            {
                if(check(hash,newHash)) return true;
            }
            r++;
        }
        return false;
    }

    private boolean check(int[] hash1, int[] hash2)
    {
        for(int i=0;i<26;i++)
        {
            if(hash1[i] != hash2[i]) return false;
        }
        return true;
    }
}