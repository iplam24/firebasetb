# Firebase Push Notification Server

Dự án này là một Spring Boot server đơn giản để gửi thông báo đẩy (Push Notification) qua Firebase Cloud Messaging (FCM).

## Cấu hình

1.  **Service Account Key**:
    *   Bạn cần tải file `serviceAccountKey.json` từ Firebase Console (Project Settings -> Service accounts -> Generate new private key).
    *   Đặt file này vào thư mục `src/main/resources/`.
    *   **Lưu ý:** File `serviceAccountKey.json` mẫu đã được tạo, bạn cần thay thế nội dung của nó bằng nội dung file bạn tải về từ Firebase.

## Chạy ứng dụng

Sử dụng Maven để chạy ứng dụng:
```bash
mvn spring-boot:run
```

## Swagger UI

Sau khi chạy ứng dụng, bạn có thể truy cập Swagger UI để xem và test API tại:
`http://localhost:8080/swagger-ui/index.html`

## Sử dụng API

Gửi POST request tới `http://localhost:8080/api/notifications/send` với body JSON:

```json
{
    "token": "",
    "title": "Tiêu đề thông báo",
    "body": "Nội dung thông báo"
}
```

### Ví dụ cURL

```bash
curl -X POST http://localhost:8080/api/notifications/send \
-H "Content-Type: application/json" \
-d '{
    "token": "",
    "title": "Hello",
    "body": "Test notification from Spring Boot"
}'
```
