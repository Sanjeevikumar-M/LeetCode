class Solution:
    def isHappy(self, n: int) -> bool:
        while n!=1 and n!=4:
            t = 0
            while n>0:
                r = n%10
                t+= r*r
                n = n//10
            n = t
        return n==1