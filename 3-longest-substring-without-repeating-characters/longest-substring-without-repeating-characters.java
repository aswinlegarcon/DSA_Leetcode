class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set = new HashSet<>();
        char[] arr = s.toCharArray();
        int n = arr.length;
        int l = 0;
        int r = 0;
        int len = 0;
        int maxLen = 0;
        while(r<n)
        {
            char c = arr[r];
            while(set.contains(c))
            {
                len--;
                char left = arr[l];
                set.remove(left);
                l++;
            }
            set.add(c);
            len++;
            maxLen = Math.max(len,maxLen);
            r++;
        }
        return maxLen;
    }
}