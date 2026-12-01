# Bài làm CinemaBox – Database + Backend

Họ tên:Triệu Quốc Bình
Mã sinh viên: B24DTCN082
Lớp:

## Pha 1 (không dùng AI)

Tự đánh dấu phần đã xong trước mốc 1 (chỉ để GV tham khảo, không thay cho kết quả chấm):

- [x] I1  - [x] I2  - [x] I3  - [x] Endpoint GET /api/movies/{id}/showtimes
- [x] F1  - [x] F2  - [x] F3  - [x] API khách hàng (tạo, xem, danh sách, validate, lỗi)

Ghi chú (nếu có): Pha 2 hoàn thiện tiếp booking, kiểm tra đồng thời và tài liệu trả lời.

## Pha 2 (được dùng AI)

### Cách bạn chống bán vượt số ghế khi nhiều người đặt cùng lúc

Dùng khoá ghi `PESSIMISTIC_WRITE` trên suất chiếu trong transaction đặt vé. Khi request lấy được khoá, nó kiểm tra lại `available_seats`, trừ ghế và lưu vé trong cùng transaction; request khác chờ khoá rồi mới kiểm tra lại nên không vượt số ghế. Cách này được bảo vệ đồng thời bởi khoá dòng, transaction và ràng buộc DB `available_seats >= 0`; cần chạy lại bằng `gradlew test` để kiểm chứng trên dữ liệu thực.

### Cách bạn hoàn tác khi thanh toán lỗi

Gọi cổng thanh toán trước khi tạo booking hoặc trừ ghế. Khi cổng ném `PaymentFailedException`, exception được phát ra trong phương thức `@Transactional`; không có thay đổi booking/ghế nào được commit. Test `BookingPaymentTest.thanhToanBiTuChoiThiGiuNguyenGheVaKhongCoBooking` kiểm tra mã 402; dữ liệu ghế/vé được bảo toàn nhờ transaction.

### Test bạn đã viết (tên lớp, tên test, mỗi test kiểm tra điều gì)

- `TuKiemTraTest.apiMauTraVePhim`: kiểm tra API mẫu `/api/movies/1` trả 200 và dữ liệu đúng.
- `TuKiemTraTest.loiKhongTimThayDungDinhDangChung`: kiểm tra lỗi 404 của API phim đúng khung `ApiError`.
- `BookingPaymentTest.thanhToanBiTuChoiThiGiuNguyenGheVaKhongCoBooking`: gửi đặt vé với số tiền vượt hạn mức, kiểm tra 402 `PAYMENT_FAILED` và dữ liệu không được tạo/trừ.

### Nhật ký dùng AI

| # | Bạn hỏi AI điều gì | AI gợi ý gì | Bạn giữ / sửa / bỏ, vì sao |
|---|---|---|---|
| 1 | Hỏi AI cách hoàn thiện các truy vấn SQL và ràng buộc bảng theo đúng tên cột của đề | Gợi ý JOIN, GROUP BY, HAVING và CHECK/UNIQUE/FOREIGN KEY | Giữ cấu trúc; tự chỉnh lại theo dữ liệu và tên cột chính xác của schema | 
| 2 | Hỏi AI cách làm đồng thời an toàn cho đặt vé và API customer/booking | Gợi ý pessimistic lock, DTO/service/controller và exception handler | Giữ pessimistic lock vì phù hợp suất hot; đã kiểm tra luồng commit/rollback và ràng buộc ghế không âm | 
| 3 | Hỏi AI cách viết test thanh toán lỗi theo JUnit 5/MockMvc | Gợi ý test Spring Boot gửi POST booking và kiểm tra 402 | Giữ test; chỉnh lại dữ liệu suất/khách và kiểm tra response/payment rollback |
