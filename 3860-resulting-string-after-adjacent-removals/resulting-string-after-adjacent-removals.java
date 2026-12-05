class Solution {
    public String resultingString(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<n;i++)
        {
            char cur = s.charAt(i);
            if(sb.length()>0)
            {
                char prev = sb.charAt(sb.length()-1);
                if(isConsecutive(cur,prev)) 
                {
                    sb.deleteCharAt(sb.length()-1);
                    continue;
                }
            }
            sb.append(cur);
        }
        return sb.toString();
    }

    private boolean isConsecutive(int cur,int prev)
    {
        int diff = Math.abs(cur-prev);
        return diff==1 || diff==25;
    }
}