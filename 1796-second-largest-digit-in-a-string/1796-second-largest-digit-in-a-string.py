class Solution:
    def secondHighest(self, s: str) -> int:
        f = -1
        sec = -1

        for c in s:
            if(c.isdigit()):
                num = int(c)
                
                if num > f:
                    sec = f
                    f = num
                elif num > sec and num != f:
                    sec = num
        return sec