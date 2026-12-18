
# Smart Calculator

Ứng dụng máy tính Android được xây dựng bằng **Kotlin** và **Jetpack Compose**. Ứng dụng hỗ trợ các phép tính cơ bản và nâng cao, hiển thị kết quả, quản lý lịch sử phép tính, xem chi tiết và sử dụng lại phép tính cũ.

## 1. Giới thiệu

**Smart Calculator** cung cấp giao diện máy tính đơn giản, dễ sử dụng trên thiết bị Android. Người dùng có thể nhập hai số, chọn phép toán, thực hiện tính toán và xem lại những phép tính đã thực hiện.

Dự án được phát triển bằng Android Studio, sử dụng Jetpack Compose để xây dựng giao diện và ViewModel để quản lý trạng thái ứng dụng.

## 2. Chức năng chính

### 2.1. Tính toán

Ứng dụng hỗ trợ 6 phép toán:

| Ký hiệu | Phép toán | Mô tả |
|---|---|---|
| + | Addition | Phép cộng |
| − | Subtraction | Phép trừ |
| × | Multiplication | Phép nhân |
| ÷ | Division | Phép chia |
| % | Modulo | Phép chia lấy dư |
| ^ | Power | Phép lũy thừa |

Các thao tác trên màn hình chính:
- Nhập số thứ nhất (First number).
- Nhập số thứ hai (Second number).
- Chọn phép toán mong muốn.
- Nhấn Calculate để thực hiện.
- Xem kết quả tại khu vực RESULT.
- Nhấn Reset để xóa dữ liệu nhập.
- Nhấn Operations để xem các phép toán.

### 2.2. Kiểm tra dữ liệu đầu vào

Ứng dụng kiểm tra dữ liệu trước khi tính toán:
- Kiểm tra dữ liệu nhập có phải số hợp lệ hay không.
- Không chấp nhận dữ liệu không hợp lệ.
- Không cho phép chia cho 0.
- Không cho phép chia lấy dư cho 0.
- Kiểm tra kết quả tính toán.

### 2.3. Lịch sử phép tính

Ứng dụng cung cấp chức năng quản lý lịch sử:
- Tự động lưu phép tính sau khi thực hiện thành công.
- Hiển thị các phép tính gần đây trên màn hình chính.
- Xem toàn bộ lịch sử thông qua View History.
- Chạm vào một phép tính để xem chi tiết.
- Nhấn giữ một phép tính để xóa.
- Xóa toàn bộ lịch sử thông qua Clear History.

### 2.4. Chi tiết phép tính

Màn hình Calculation Details hiển thị:
- First number: Số thứ nhất.
- Second number: Số thứ hai.
- Operation: Phép toán.
- Result: Kết quả.
- Time: Thời gian thực hiện.

Các chức năng bổ sung:
- **Reuse Calculation:** Sử dụng lại phép tính cũ.
- **Share Result:** Chia sẻ kết quả.
- **Delete Calculation:** Xóa phép tính.

### 2.5. Giao diện sáng và tối

Ứng dụng hỗ trợ hai chế độ:
- Light Mode: Giao diện sáng.
- Dark Mode: Giao diện tối.

Người dùng có thể chuyển đổi chế độ bằng công tắc Dark trên màn hình chính.

## 3. Giao diện ứng dụng

### 3.1. Màn hình chính (Calculator Screen)

Màn hình chính cho phép người dùng nhập hai số, lựa chọn phép toán, thực hiện tính toán và xem kết quả.

![Calculator Screen](screenshots/calculator-home.webp)

### 3.2. Màn hình lịch sử (Calculation History)

Màn hình lịch sử hiển thị danh sách các phép tính đã thực hiện. Người dùng có thể chọn một phép tính để xem chi tiết hoặc xóa lịch sử.

![Calculation History](screenshots/calculation-history.webp)

### 3.3. Màn hình chi tiết (Calculation Details)

Màn hình chi tiết hiển thị thông tin đầy đủ của một phép tính, bao gồm biểu thức, kết quả, dữ liệu đầu vào và thời gian thực hiện.

Người dùng có thể sử dụng lại phép tính, chia sẻ kết quả hoặc xóa phép tính.

![Calculation Details](screenshots/calculation-details.webp)

## 4. Công nghệ sử dụng

| Công nghệ | Vai trò |
|---|---|
| Kotlin | Ngôn ngữ lập trình chính |
| Android Studio | Môi trường phát triển |
| Jetpack Compose | Xây dựng giao diện |
| Material 3 | Thiết kế giao diện |
| Navigation Compose | Điều hướng giữa các màn hình |
| ViewModel | Quản lý trạng thái ứng dụng |
| Gradle Kotlin DSL | Quản lý cấu hình và build |
| JUnit | Hỗ trợ kiểm thử |

## 5. Cấu trúc dự án

```text
Calculator/
│
├── app/
│   └── src/
│       ├── main/
│       │   ├── java/
│       │   │   └── com/
│       │   │       └── ...
│       │   │           ├── MainActivity.kt
│       │   │           ├── model/
│       │   │           │   └── Calculation.kt
│       │   │           └── ui/
│       │   │               ├── AppNavigation.kt
│       │   │               ├── CalculationRow.kt
│       │   │               ├── CalculatorScreen.kt
│       │   │               ├── CalculatorViewModel.kt
│       │   │               ├── DetailScreen.kt
│       │   │               ├── HistoryScreen.kt
│       │   │               └── theme/
│       │   │                   ├── Color.kt
│       │   │                   ├── Theme.kt
│       │   │                   └── Type.kt
│       │   ├── res/
│       │   └── AndroidManifest.xml
│       │
│       ├── androidTest/
│       └── test/
│
├── gradle/
├── screenshots/
│   ├── calculator-home.webp
│   ├── calculation-history.webp
│   └── calculation-details.webp
│
├── README.md
├── build.gradle.kts
├── gradle.properties
├── settings.gradle.kts
├── gradlew
└── gradlew.bat
```

## 6. Mô tả các file quan trọng

| File | Chức năng |
|---|---|
| MainActivity.kt | Khởi chạy ứng dụng và thiết lập giao diện |
| Calculation.kt | Định nghĩa dữ liệu và các loại phép toán |
| AppNavigation.kt | Quản lý điều hướng giữa các màn hình |
| CalculatorScreen.kt | Giao diện máy tính |
| CalculatorViewModel.kt | Xử lý tính toán và quản lý lịch sử |
| HistoryScreen.kt | Hiển thị lịch sử phép tính |
| DetailScreen.kt | Hiển thị thông tin chi tiết phép tính |
| CalculationRow.kt | Thành phần giao diện dùng chung |
| Color.kt | Khai báo màu sắc |
| Theme.kt | Thiết lập giao diện sáng và tối |
| Type.kt | Thiết lập kiểu chữ |

## 7. Yêu cầu hệ thống

- Android Studio.
- Kotlin.
- Android SDK 37 theo cấu hình dự án.
- Gradle Wrapper.
- Android Emulator hoặc thiết bị Android.
- Android 7.0 (API 24) trở lên theo cấu hình minSdk.

## 8. Hướng dẫn cài đặt và chạy dự án

### Bước 1: Clone Repository

```bash
git clone https://github.com/Shin-Neo/Calculator.git
```

### Bước 2: Mở dự án

1. Khởi động Android Studio.
2. Chọn Open.
3. Chọn thư mục Calculator vừa tải về.
4. Chờ Gradle Sync hoàn tất.

### Bước 3: Chạy ứng dụng

1. Khởi động Android Emulator hoặc kết nối điện thoại Android.
2. Chọn thiết bị chạy ứng dụng.
3. Nhấn nút Run.
4. Chờ ứng dụng được cài đặt và khởi chạy.

## 9. Hướng dẫn sử dụng

1. Mở ứng dụng Smart Calculator.
2. Nhập số thứ nhất vào First number.
3. Nhập số thứ hai vào Second number.
4. Chọn phép toán mong muốn.
5. Nhấn Calculate.
6. Xem kết quả tại RESULT.
7. Nhấn View History để xem lịch sử.
8. Chọn một phép tính để xem chi tiết.
9. Sử dụng Reuse Calculation, Share Result hoặc Delete Calculation.
10. Bật Dark để chuyển sang giao diện tối.

## 10. Kiểm thử ứng dụng

Một số trường hợp kiểm thử đề xuất:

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

Các trường hợp trên là đề xuất kiểm thử, không phải kết quả của báo cáo kiểm thử tự động.

## 11. Phạm vi hiện tại và hướng phát triển

### Phạm vi hiện tại

- Hỗ trợ sáu phép toán.
- Kiểm tra dữ liệu đầu vào.
- Xử lý các trường hợp chia cho 0.
- Quản lý lịch sử phép tính.
- Xem chi tiết phép tính.
- Sử dụng lại phép tính cũ.
- Chia sẻ kết quả.
- Hỗ trợ giao diện sáng và tối.

**Lưu ý:** Lịch sử hiện được quản lý trong bộ nhớ thông qua ViewModel, chưa tích hợp Room Database. Vì vậy, dữ liệu lịch sử không được đảm bảo lưu lại sau khi ứng dụng bị đóng.

### Hướng phát triển

- Tích hợp Room Database để lưu lịch sử lâu dài.
- Bổ sung chức năng tìm kiếm lịch sử.
- Bổ sung thêm các phép toán khoa học.
- Cải thiện giao diện người dùng.
- Bổ sung kiểm thử tự động.

## 12. Thông tin dự án

- **Project Name:** Smart Calculator
- **Platform:** Android
- **Programming Language:** Kotlin
- **UI Framework:** Jetpack Compose
- **IDE:** Android Studio

**GitHub:** https://github.com/Shin-Neo/Calculator

---

**Smart Calculator - Android Application**
