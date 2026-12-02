class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Integer,Integer> subset = new HashMap<>();
        subset.put(0,1);
        int total = 0;
        int count = 0;
        for(int i:nums){
            total+=i;
            count+=subset.getOrDefault(total-k,0);
            subset.put(total,subset.getOrDefault(total,0)+1);
        }
        return count;
    }
}