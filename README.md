# MovieWeb

🎬 **MovieWeb** là một dự án web xem phim trực tuyến, được xây dựng với Java Spring Boot, áp dụng các mẫu thiết kế OOP hiện đại như Decorator và Proxy.

---

## 🚀 Tính năng nổi bật
- Đăng ký/Đăng nhập người dùng
- Xem phim trực tuyến với phụ đề
- Phân quyền xem phim (thường/premium)
- Thêm quảng cáo (Decorator Pattern)
- Bảo vệ truy cập video (Proxy Pattern)

---

## 🏗️ Kiến trúc dự án
- **Spring Boot**: Backend API
- **Thymeleaf**: Giao diện HTML động
- **OOP Patterns**: Decorator, Proxy
- **Hệ quản trị CSDL**: (tuỳ chỉnh cấu hình)

---

## 📁 Cấu trúc thư mục
```
movieweb/
├── src/main/java/com/example/movie/
│   ├── controller/      # Controller Spring
│   ├── model/           # Entity, Model
│   ├── patterns/        # Decorator & Proxy
│   └── repository/      # Repository
├── src/main/resources/
│   ├── templates/       # Giao diện HTML
│   └── application.properties
└── video/               # Thư mục chứa video, phụ đề
```

---

## ⚡ Hướng dẫn cài đặt & chạy dự án

### 1. Yêu cầu hệ thống
- Java 17 trở lên
- Maven 3.6+

### 2. Cài đặt
```bash
# Clone dự án
$ git clone <repo-url>
$ cd movieweb

# Build project
$ mvn clean install
```

### 3. Chạy ứng dụng
```bash
$ mvn spring-boot:run
```

- Truy cập: [http://localhost:8080](http://localhost:8080)

### 4. Tuỳ chỉnh cấu hình
- Sửa file `src/main/resources/application.properties` để cấu hình database, port, ...

---

> **MovieWeb** – Nơi trải nghiệm phim ảnh đỉnh cao, học hỏi lập trình OOP qua thực tế!
