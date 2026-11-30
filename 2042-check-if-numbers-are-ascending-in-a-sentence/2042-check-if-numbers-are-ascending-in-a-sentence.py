class Solution:
    def areNumbersAscending(self, s: str) -> bool:
        prev=0
        sl=s.split()
        for i in sl:
            if i.isdigit():
                num=int(i)
                if num<=prev:
                    return False
                prev=num
        return True