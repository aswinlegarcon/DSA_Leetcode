class Solution {
    public int minDeletion(String s, int k) {
        int[] hash = new int[26];
        int n = s.length();
        for(int i=0;i<n;i++)
        {
            hash[s.charAt(i)-'a']++;
        }
        Arrays.sort(hash);
        int count = 0;
        for(int i=25-k;i>=0;i--)
        {
            count += hash[i];
        }
        return count;
    }
}