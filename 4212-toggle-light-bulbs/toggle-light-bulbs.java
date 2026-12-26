class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] map = new int[101];
        for(int i:bulbs){
            map[i]++;
        }
        List<Integer> res = new ArrayList<>();
        for(int i=0;i<101;i++){
            if(map[i]%2!=0){
                res.add(i);
            }
        }
        return res;
    }
}