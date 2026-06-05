# Phần 1 - Phân tích logic

Người dùng phải đăng nhập lại sau 30 giây vì biến `ACCESS_TOKEN_EXPIRATION_MS` đang được cấu hình là:

```java
TimeUnit.SECONDS.toMillis(30)
```

Điều này có nghĩa Access Token chỉ có thời hạn **30 giây**.

Trong khi đó, yêu cầu nghiệp vụ quy định Access Token phải có thời hạn **15 phút**. Vì token hết hạn quá nhanh nên khi người dùng gửi request sau 30 giây, token không còn hợp lệ và hệ thống yêu cầu đăng nhập lại.