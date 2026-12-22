# Lớp: 08
# ĐỒ ÁN CUỐI KỲ: CẤU TRÚC DỮ LIỆU VÀ GIẢI THUẬT
## Đề tài 14: Hệ thống Quản lý điểm sinh viên
### Thông tin nhóm
- **Tên nhóm:** Nhóm 11
- **Tên đề tài:** Đề tài 14 - Hệ thống Quản lý điểm sinh viên
- **Thành viên:**
  1. **25110201** - Trương Xuân Hiếu
  2. **25110134** - Nguyễn Hải Anh
  3. **25110145** - Huỳnh Thái Bảo

### 1. Cấu trúc thư mục
- `src/`: Mã nguồn Java thuần (không sử dụng các lớp cấu trúc dữ liệu có sẵn của `java.util` cho danh sách động, sắp xếp, bảng băm, ngăn xếp).
  - `SinhVien.java`: Mô hình dữ liệu sinh viên, tính GPA hệ 4 và xếp loại học lực.
  - `MyArrayList.java`: Danh sách mảng động tự cài đặt với cơ chế nhân đôi dung lượng (`resize`).
  - `MergeSort.java`: Thuật toán sắp xếp trộn ổn định (`stable`) hỗ trợ đa tiêu chí (GPA, Họ tên, MSSV).
  - `MyHashTable.java`: Bảng băm tự cài đặt xử lý đụng độ bằng nối kết (`Separate Chaining`) và tự động `rehash` khi hệ số tải > 0.75.
  - `SearchAlgorithms.java`: Cài đặt Tìm kiếm nhị phân `O(log n)` và Tìm kiếm tuần tự `O(n)`.
  - `MyStack.java` & `GradeEditAction.java`: Ngăn xếp tự cài đặt phục vụ chức năng hoàn tác (`Undo`) thao tác sửa điểm.
  - `StudentManager.java`: Xử lý đọc/ghi CSV, thống kê lớp, lọc cảnh báo học vụ và đo thực nghiệm 100.000 sinh viên.
  - `Main.java`: Giao diện dòng lệnh (CLI) tương tác.
- `data/sinhvien_mau.csv`: Dữ liệu mẫu định dạng CSV.

### 2. Hướng dẫn biên dịch và chạy chương trình
Mở Terminal / Command Prompt tại thư mục gốc `DeTai14_QuanLyDiemSinhVien`:

```bash
# Biên dịch toàn bộ mã nguồn vào thư mục bin
mkdir -p bin
javac -encoding UTF-8 -d bin src/*.java

# Chạy chương trình
java -cp bin Main
```
