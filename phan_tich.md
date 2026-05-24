# So sánh @RestControllerAdvice vs @AfterThrowing trong Spring

## 1. Bảng phân tích

| Tiêu chí | @RestControllerAdvice | @AfterThrowing |
|----------|----------------------|----------------|
| **Phạm vi hoạt động** | Áp dụng cho toàn bộ tầng Web (Controller), tự động bắt các Exception khi trả về HTTP Response. | Áp dụng cho tầng Service/Repository, chỉ kích hoạt khi method ném Exception. |
| **Khả năng can thiệp đổi cấu trúc JSON trả về** | Rất mạnh: có thể định nghĩa `@ExceptionHandler` để trả về JSON chuẩn như {"status":404,"message":"Không tìm thấy"}. | Không phù hợp: không can thiệp trực tiếp vào Response, chỉ chạy logic sau khi Exception bị ném. |
| **Khả năng ghi Log ngầm** | Có thể ghi log, nhưng thường dùng cho log đơn giản (ví dụ: warning). Nếu log chi tiết stacktrace thì dễ vi phạm quy tắc không lộ ra ngoài. | Rất phù hợp: ghi log chi tiết vào file nội bộ, không ảnh hưởng đến Response. |
| **Độ sạch kiến trúc** | Giữ cho Controller gọn gàng, không cần try-catch thủ công. | Giữ cho Service gọn gàng, không cần try-catch lồng nhau. |
| **Mục tiêu chính** | Chuẩn hóa HTTP Response cho Client. | Audit/Debug nội bộ hệ thống. |


## 2. Lựa chọn

- **HTTP Response (JSON chuẩn)** → Dùng **@RestControllerAdvice**
- **Audit Log bí mật (ghi file, stacktrace)** → Dùng **@AfterThrowing**


