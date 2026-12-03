class Solution {
    public String reverseVowels(String s) {
        char[] ch = s.toCharArray();
        String vowels = "AEIOUaeiou";
        int i = 0;
        int j = s.length()-1;
        while(i<=j){
            if(vowels.indexOf(ch[i]) != -1){
                while(vowels.indexOf(ch[j]) == -1){
                    j--;
                }
                char t = ch[i];
                ch[i] = ch[j];
                ch[j] = t;
            }
            else if(vowels.indexOf(ch[j]) != -1){
                while(vowels.indexOf(ch[i]) == -1){
                    i++;
                }
                char t = ch[j];
                ch[j] = ch[i];
                ch[i] = t;
            }
            i++;
            j--;
        }
        return new String(ch);
    }
}