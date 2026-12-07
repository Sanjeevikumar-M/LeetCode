class Solution:
    def isPalindrome(self, s: str) -> bool:
        n = ''
        s = s.lower()
        for i in range(len(s)-1,-1,-1):
            if s[i].isalnum():
                n+=s[i]
        return n==n[::-1]