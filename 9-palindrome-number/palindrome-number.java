class Solution {
    public boolean isPalindrome(int x) {
        if(x<0){
            return false;
        }
        int temp = x;
        int n = 0;
        while(temp>0){
            int rem = temp%10;
            n = (n*10)+rem;
            temp/=10;
        }
        return n==x;
    }
}