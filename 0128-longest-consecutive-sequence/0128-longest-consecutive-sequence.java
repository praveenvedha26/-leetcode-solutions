class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer>set=new HashSet<>();
        int max=0;
        for(int i:nums){set.add(i);}
        for(int i:set){
            int c=0;
            if(set.contains(i-1)){continue;}
            else{
                c++;
                int j=i;
                while(set.contains(j+1)){
                    c++;
                    j++;
                }
            }
            max=Math.max(max,c);
        }
        return max;
    }
}