class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s.length()==0){return 0;}
        int max=0;
        int i=0;
        HashMap<Character,Integer>map=new HashMap<>();
        for(int j=0;j<s.length();j++){
            map.put(s.charAt(j),map.getOrDefault(s.charAt(j),-1)+1);
            if(j!=0 && map.get(s.charAt(j))>0){
                while(s.charAt(i)!=s.charAt(j)){
                    map.put(s.charAt(i),map.get(s.charAt(i))-1);
                    i++;
                }
                map.put(s.charAt(i),map.get(s.charAt(i))-1);
                i++;
            }
            max=Math.max(max,j-i);
        }
        return max+1;
    }
}