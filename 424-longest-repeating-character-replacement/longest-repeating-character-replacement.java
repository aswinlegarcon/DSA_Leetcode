class Solution {
    public int characterReplacement(String s, int k) {
        int n = s.length();
        int l = 0;
        int r = 0;
        int[] hash = new int[26];
        int maxFreq = 0;
        int maxLen = 0;
        
        while(r<n)
        {
            char c = s.charAt(r);
            hash[c-'A']++;
            maxFreq = Math.max(maxFreq,hash[c-'A']);
            if((r-l+1) - maxFreq > k)
            {
                hash[s.charAt(l)-'A']--;
                l++;
            }
            maxLen = Math.max(maxLen,(r-l+1));
            r++;
        }

        return maxLen;
    }
}