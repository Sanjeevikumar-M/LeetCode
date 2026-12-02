class Solution:
    def missingNumber(self, nums: list[int]) -> int:
        n = len(nums)
        s1 = sum(nums)
        s2 = (n*(n+1))//2
        return abs(s1-s2)