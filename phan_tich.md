# Đề xuất & So sánh: `@RestControllerAdvice` vs `@AfterThrowing`

| Tiêu chí | `@RestControllerAdvice` | `@AfterThrowing` |
|---|---|---|
| Phạm vi hoạt động | Hoạt động ở tầng Web (Controller), bắt và xử lý exception trước khi trả HTTP response. | Hoạt động theo pointcut AOP (ví dụ tầng Service), chạy sau khi method ném exception. |
| Khả năng can thiệp đổi cấu trúc JSON trả về | **Mạnh**: Chủ động chuẩn hóa response body (status, message, format JSON), set HTTP status code rõ ràng. | **Yếu/Không phù hợp**: Không sinh/đổi trực tiếp HTTP response body; mục tiêu chính không phải trả dữ liệu cho client. |
| Khả năng ghi Log ngầm | Có thể ghi log, nhưng dễ trộn trách nhiệm giữa xử lý response và audit log. | **Rất phù hợp**: Ghi log ngầm tập trung, không cần `try-catch` lồng nhau trong Service, giữ code nghiệp vụ sạch. |
| Ưu điểm | Chuẩn hóa lỗi API toàn cục, ẩn stacktrace khỏi client, dễ kiểm soát contract JSON. | Tách biệt concern logging, áp dụng xuyên suốt theo pointcut, không làm “rác” tầng Service. |
| Nhược điểm | Không nên gánh toàn bộ logic audit nội bộ nếu muốn tách trách nhiệm. | Không thay thế được cơ chế chuẩn hóa HTTP response cho frontend. |

## Kết luận đề xuất

- Dùng `@RestControllerAdvice` để xử lý lỗi và trả JSON chuẩn cho Client.
- Dùng `@AfterThrowing` để ghi log chi tiết nội bộ (bí mật) ở tầng Service.
- Kết hợp cả hai sẽ đáp ứng đồng thời: API sạch/chuẩn và hệ thống có log debug đầy đủ.
