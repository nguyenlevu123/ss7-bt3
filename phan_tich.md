# Phan tich bai 3

## Input/Output

Input cua cac giao dich:

- `withdraw(double amount, String otp)`: so tien can rut va ma OTP.
- `transfer(String toUser, double amount, String otp)`: nguoi nhan, so tien va ma OTP.
- `getBalance()`: khong can OTP.

Output:

- Giao dich nhay cam dung OTP: tra ve thong bao thanh cong.
- OTP sai: tra ve thong bao that bai do sai OTP.
- OTP `null` hoac chuoi rong: tra ve thong bao loi OTP khong duoc de trong.
- `getBalance()`: tra ve so du, khong bi Aspect OTP chan.

## Vi sao dung Custom Annotation tot hon quet theo ten ham

Dung pointcut theo ten ham nhu `withdraw*` hoac `transfer*` phu thuoc vao quy uoc dat ten. Khi doi ten ham, them ham moi, hoac co ham nhay cam khong theo quy uoc, he thong bao mat co the bi bo sot.

Custom Annotation `@RequiresOTP` gan truc tiep y nghia bao mat vao phuong thuc can bao ve. Dev chi can danh dau ham nhay cam, Aspect quet annotation do va xu ly OTP. Cach nay ro rang hon, it phu thuoc vao ten ham, de mo rong va giam nguy co copy-paste logic bao mat vao Service.
