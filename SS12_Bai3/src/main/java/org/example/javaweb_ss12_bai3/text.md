# Phân tích cấu hình application.properties

## 1. Vấn đề của hard-code

Việc viết cứng (hard-code) các thông tin như:
- tên bệnh viện
- hotline
- địa chỉ database

trong code Java sẽ gây ra:

- Khó bảo trì (phải sửa nhiều file)
- Dễ sai sót khi cập nhật
- Không linh hoạt giữa các môi trường (dev, test, production)

## 2. Lợi ích của application.properties

Đưa các thông số vào file cấu hình giúp:

- Tách biệt cấu hình và code
- Dễ thay đổi mà không cần build lại project
- Quản lý tập trung (chỉ sửa 1 nơi)
- Hỗ trợ nhiều môi trường khác nhau
- Code sạch hơn, dễ đọc hơn

## 3. Kết luận

=> application.properties giúp hệ thống linh hoạt, dễ bảo trì và chuyên nghiệp hơn so với hard-code.