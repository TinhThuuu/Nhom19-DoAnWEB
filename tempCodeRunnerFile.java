import math
n=int(input("Nhập số thứ 1: "))
m=int(input("Nhập số thứ 2: "))
print("Ước chung lớn nhất là: ",math.gcd(n,m))
def  gcd_euclid(A,B)
    if B == 0
        return A;
    else 
        return gcd_euclid(B, A % B);