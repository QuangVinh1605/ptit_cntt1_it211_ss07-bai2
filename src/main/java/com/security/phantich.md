# Phân tích: Lỗi logic trong AOP Security

## 1. Vấn đề hiện tại
Trong file `SecurityAspect`, phương thức `verifyUser` sử dụng annotation `@Before`.
- Khi điều kiện kiểm tra quyền thất bại (user không phải ADMIN), code chỉ thực hiện lệnh:
  `System.out.println("!! TRUY CẬP BỊ TỪ CHỐI !!");`
- **Hậu quả:** Lệnh `println` chỉ in ra màn hình, nhưng luồng thực thi của phương thức gốc (ví dụ: `addProduct`) **VẪN TIẾP TỤC CHẠY**.
- Điều này dẫn đến việc dữ liệu vẫn được thêm vào hệ thống mặc dù user không có quyền, gây ra lỗ hổng bảo mật nghiêm trọng.

## 2. Nguyên nhân
- Annotation `@Before` chỉ chạy *trước* phương thức
- Nếu không có lệnh `throw` (ném ngoại lệ) hoặc `return` (trong trường hợp @Around), Spring AOP không thể ngăn chặn việc gọi phương thức gốc (`proceed()` mặc định được gọi).

## 3. Giải pháp
- Thay đổi hành vi: Khi phát hiện quyền không đủ, buộc phải ném ra một `RuntimeException` (hoặc custom exception như `AccessDeniedException`).
- Khi ngoại lệ được ném ra trong Advice, luồng thực thi sẽ bị dừng ngay lập tức, và phương thức gốc **KHÔNG BAO GIỜ** được gọi đến.
- Spring sẽ tự động bắt ngoại lệ này và trả về lỗi (thường là 403 Forbidden) cho client.