class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] hash = new int[128];
        Arrays.fill(hash,-1);
        int left = 0;
        int max = 0;
        for(int right=0;right<s.length();right++){
            char ch = s.charAt(right);
            if(hash[ch]!=-1){
                if(hash[ch]>=left){
                    left = hash[ch]+1;
                }
            }
            max = Math.max(max,right-left+1);
            hash[ch] = right;
        }
        return max;
    }
}