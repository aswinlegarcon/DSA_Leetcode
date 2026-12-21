class Solution {
    public boolean equalFrequency(String word) {
        int n = word.length();
        HashMap<Character,Integer> map = new HashMap<>();
        for(int i=0;i<n;i++)
        {
            char c = word.charAt(i);
            map.put(c,map.getOrDefault(c,0)+1);
        }
        if(map.size()==1) return true;
        int max = 0;
        int min = Integer.MAX_VALUE;
        for(char key:map.keySet())
        {
            int freq = map.get(key);
            max = Math.max(max,freq);
            min = Math.min(min,freq);
        }
        if(max==1) return true;
        int minCount = 0;
        int maxCount = 0;
        for(int freq:map.values())
        {
            if(freq==min) minCount++;
            if(freq==max) maxCount++;
        }

        if((min==1 && minCount==1) && maxCount==map.size()-1) return true;
        if(max-min==1 && maxCount==1 && minCount==map.size()-1) return true;
        return false;
    }
}