
# Smart Calculator

## 1. Giới thiệu

Smart Calculator là ứng dụng máy tính trên nền tảng Android, được phát triển bằng Kotlin và Jetpack Compose trên Android Studio.

Ứng dụng giúp người dùng thực hiện các phép tính toán cơ bản và nâng cao, xem kết quả, lưu lịch sử phép tính và xem lại chi tiết những phép tính đã thực hiện.

## 2. Chức năng chính

### 2.1. Máy tính

Ứng dụng hỗ trợ 6 phép toán:

| Ký hiệu | Chức năng |
|---|---|
| + | Phép cộng |
| − | Phép trừ |
| × | Phép nhân |
| ÷ | Phép chia |
| % | Phép chia lấy dư |
| ^ | Phép lũy thừa |

Người dùng có thể:
- Nhập số thứ nhất.
- Nhập số thứ hai.
- Chọn phép toán.
- Nhấn Calculate để thực hiện tính toán.
- Xem kết quả tại khu vực RESULT.
- Nhấn Reset để xóa dữ liệu nhập.

### 2.2. Kiểm tra dữ liệu

Ứng dụng có chức năng kiểm tra dữ liệu đầu vào:
- Kiểm tra hai giá trị nhập vào có phải số hợp lệ hay không.
- Không cho phép chia cho 0.
- Không cho phép chia lấy dư cho 0.
- Kiểm tra kết quả tính toán hợp lệ.
- Hiển thị thông báo khi dữ liệu không hợp lệ.

### 2.3. Lịch sử tính toán

Ứng dụng hỗ trợ quản lý lịch sử phép tính:
- Tự động lưu phép tính sau khi thực hiện thành công.
- Hiển thị các phép tính gần đây.
- Xem toàn bộ lịch sử.
- Xem chi tiết từng phép tính.
- Xóa một phép tính.
- Xóa toàn bộ lịch sử.

### 2.4. Chi tiết phép tính

Người dùng có thể chọn một phép tính trong lịch sử để xem:
- Số thứ nhất.
- Số thứ hai.
- Phép toán.
- Kết quả.
- Thời gian thực hiện.

Các chức năng bổ sung:
- Reuse Calculation: Sử dụng lại phép tính cũ.
- Share Result: Chia sẻ kết quả.
- Delete Calculation: Xóa phép tính.

### 2.5. Giao diện sáng và tối

Ứng dụng hỗ trợ hai chế độ giao diện:
- Light Mode: Giao diện sáng.
- Dark Mode: Giao diện tối.

Người dùng có thể chuyển đổi bằng công tắc Dark trên màn hình chính.

## 3. Công nghệ sử dụng

| Công nghệ | Mục đích |
|---|---|
| Kotlin | Ngôn ngữ lập trình |
| Android Studio | Môi trường phát triển |
| Jetpack Compose | Xây dựng giao diện |
| Material 3 | Thiết kế giao diện |
| Navigation Compose | Điều hướng giữa các màn hình |
| ViewModel | Quản lý trạng thái ứng dụng |
| Gradle | Quản lý và xây dựng dự án |
| JUnit | Hỗ trợ kiểm thử |

## 4. Cấu trúc dự án

```text
Calculator/
│
├── app/
│   └── src/
│       ├── main/
│       │   ├── java/
│       │   │   └── com/example/calculator/
│       │   │       │
│       │   │       ├── MainActivity.kt
│       │   │       │
│       │   │       ├── model/
│       │   │       │   └── Calculation.kt
│       │   │       │
│       │   │       └── ui/
│       │   │           ├── AppNavigation.kt
│       │   │           ├── CalculationRow.kt
│       │   │           ├── CalculatorScreen.kt
│       │   │           ├── CalculatorViewModel.kt
│       │   │           ├── DetailScreen.kt
│       │   │           ├── HistoryScreen.kt
│       │   │           │
│       │   │           └── theme/
│       │   │               ├── Color.kt
│       │   │               ├── Theme.kt
│       │   │               └── Type.kt
│       │   │
│       │   ├── res/
│       │   └── AndroidManifest.xml
│       │
│       ├── androidTest/
│       └── test/
│
├── gradle/
├── build.gradle.kts
├── gradle.properties
├── settings.gradle.kts
└── gradlew
```

## 5. Mô tả các file chính

| File | Chức năng |
|---|---|
| MainActivity.kt | Khởi chạy ứng dụng và thiết lập giao diện chính |
| Calculation.kt | Định nghĩa dữ liệu và các loại phép toán |
| AppNavigation.kt | Quản lý điều hướng giữa các màn hình |
| CalculatorScreen.kt | Giao diện máy tính |
| CalculatorViewModel.kt | Xử lý logic tính toán và quản lý lịch sử |
| HistoryScreen.kt | Hiển thị lịch sử phép tính |
| DetailScreen.kt | Hiển thị thông tin chi tiết phép tính |
| CalculationRow.kt | Các thành phần giao diện dùng chung |
| Color.kt | Khai báo màu sắc |
| Theme.kt | Thiết lập giao diện sáng và tối |
| Type.kt | Thiết lập kiểu chữ |

## 6. Yêu cầu hệ thống

- Android Studio.
- Kotlin.
- Android SDK 37.
- Gradle.
- Android Emulator hoặc thiết bị Android.
- Android 7.0 (API 24) trở lên.

## 7. Hướng dẫn cài đặt

### Bước 1: Clone Repository

```bash
git clone https://github.com/Shin-Neo/Calculator.git
```

### Bước 2: Mở dự án

1. Mở Android Studio.
2. Chọn Open.
3. Chọn thư mục Calculator vừa tải về.
4. Chờ Gradle Sync hoàn tất.

### Bước 3: Chạy ứng dụng

1. Khởi động Android Emulator hoặc kết nối điện thoại.
2. Chọn thiết bị chạy ứng dụng.
3. Nhấn nút Run.
4. Chờ ứng dụng được cài đặt và khởi chạy.

## 8. Hướng dẫn sử dụng

1. Mở ứng dụng Smart Calculator.
2. Nhập số thứ nhất vào First number.
3. Nhập số thứ hai vào Second number.
4. Chọn phép toán mong muốn.
5. Nhấn Calculate.
6. Xem kết quả tại RESULT.
7. Nhấn View History để xem lịch sử.
8. Chọn một phép tính để xem chi tiết.
9. Sử dụng các chức năng chia sẻ, xóa hoặc tính toán lại.
10. Bật Dark để chuyển sang giao diện tối.

## 9. Các trường hợp kiểm thử

| Trường hợp | Dữ liệu | Kết quả mong đợi |
|---|---|---|
| Cộng | 10 + 5 | 15 |
| Trừ | 10 - 5 | 5 |
| Nhân | 10 × 5 | 50 |
| Chia | 10 ÷ 5 | 2 |
| Chia lấy dư | 10 % 3 | 1 |
| Lũy thừa | 2 ^ 3 | 8 |
| Chia cho 0 | 10 ÷ 0 | Thông báo lỗi |
| Thiếu dữ liệu | Để trống một ô | Thông báo lỗi |
| Dữ liệu không hợp lệ | Nhập ký tự chữ | Thông báo lỗi |
| Xem lịch sử | Thực hiện nhiều phép tính | Hiển thị lịch sử |
| Xóa lịch sử | Chọn Clear History | Xóa danh sách |

## 10. Hướng phát triển

Trong tương lai, ứng dụng có thể được cải thiện bằng cách:

- Sử dụng Room Database để lưu lịch sử lâu dài.
- Bổ sung chức năng tìm kiếm lịch sử.
- Bổ sung thêm các phép toán khoa học.
- Cải thiện giao diện người dùng.
- Bổ sung thêm các bài kiểm thử tự động.

## 11. Thông tin dự án

- Project Name: Smart Calculator
- Platform: Android
- Language: Kotlin
- UI Framework: Jetpack Compose
- IDE: Android Studio

GitHub: https://github.com/Shin-Neo/Calculator

---

**Smart Calculator - Android Application**
