# vti_intern
# Demo Product - Spring Boot

## Giới thiệu

Đây là project demo quản lý Product sử dụng:

* Spring Boot
* Spring Data JPA
* Thymeleaf
* MySQL

Chức năng chính:

* Thêm sản phẩm
* Sửa sản phẩm
* Xóa sản phẩm
* Hiển thị danh sách sản phẩm

---

## Công nghệ sử dụng

* Java 17+
* Spring Boot
* Hibernate (JPA)
* Thymeleaf
* MySQL
* Maven

---

## Cách chạy project

### 1. Clone repo

```bash
git clone https://github.com/xuantruong-0125/vti_intern.git
cd vti_intern
```

### 2. Cấu hình database

Tạo database MySQL ở local:

```sql
CREATE DATABASE demo_product;
```

Cập nhật file `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/demo_product
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

### 3. Chạy project

```bash
mvn spring-boot:run
```

Hoặc chạy file:

```
DemoProductApplication.java
```

---

### 4. Truy cập

Mở trình duyệt:

```
http://localhost:8080
```


## Giao diện

* Form thêm/sửa product
* Bảng hiển thị danh sách product
* <img width="1918" height="903" alt="image" src="https://github.com/user-attachments/assets/bf0d7712-39dd-4b89-b33a-c43244e8b006" />


---

## Cấu trúc project

```
src/main/java/com/example/demo_product
├── controller
├── service
├── repository
├── entity
```

---



---

## Tác giả

* Nguyễn Xuân Trường - DH52201684 - Trường Đại học Công nghệ Sài Gòn
