class Solution {
    public int characterReplacement(String s, int k) {
        int maxl=0;
        int maxfreq=0;
        int l=0;
        int r=0;
        HashMap<Character,Integer>map=new HashMap<>();
        while(r<s.length()){
            map.put(s.charAt(r),map.getOrDefault(s.charAt(r),0)+1);
            maxfreq=Math.max(maxfreq,map.get(s.charAt(r)));
            while(r-l+1-maxfreq>k){
                map.put(s.charAt(l),map.get(s.charAt(l))-1);
                maxfreq=0;
                for(Integer val:map.values()){
                    maxfreq=Math.max(maxfreq,val);
                }
                l++;
            }
            maxl=Math.max(maxl,r-l+1);
            r++;
        }
        return maxl;
    }
}