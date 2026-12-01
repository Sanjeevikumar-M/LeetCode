class Solution:
    def findGCD(self, nums: list[int]) -> int:
        n = max(nums)
        m = min(nums)
        while n!=0:
            t = n
            n = m%n
            m = t
        return m