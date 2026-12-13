class Solution {
    public String replaceDigits(String s) {
        char[] arr = s.toCharArray();
        int n = arr.length;
        for(int i=1;i<n;i+=2)
        {
            arr[i] = (char)shift(arr[i-1],arr[i]-'0');
        }
        return new String(arr);
    }

    private int shift(char c,int digit)
    {
        return c + digit;
    }
}