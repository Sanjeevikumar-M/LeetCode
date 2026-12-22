class Solution {
    public int minDeletion(String s, int k) {
        Map<Character, Integer> map = new TreeMap<>(Collections.reverseOrder());
        for(char i:s.toCharArray()){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        if(map.size()<=k){
            return 0;
        }
        int j = 0;
        int[] arr = new int[map.size()];
        for(int i: map.values()){
            arr[j++] = i;
        }
        Arrays.sort(arr);
        j = 0;
        int n = arr.length;
        int count = 0;
        while(n-->k){
            count+=arr[j++];
        }
        return count;
    }
}