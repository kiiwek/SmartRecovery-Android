# Smart Recovery Android 1.3 • Đồ án Câu 1
Dùng với SmartRecovery_Nhom11_DoAnCau1(1).zip, giữ nguyên firmware. App chỉ nghe quảng bá, không cần ghép đôi.

Repo Android cũ có sẵn workflow: giải nén, kéo thư mục app vào gốc repo (ngang hàng settings.gradle), commit. Nếu dùng repo mới, đưa toàn bộ nội dung gồm .github/workflows/build.yml lên gốc repo.

Mở Actions → Build Android APK → lần chạy mới nhất → Artifacts → SmartRecovery-APK. Giải nén và cài app-debug.apk. Nếu chữ ký debug khác, gỡ bản cũ trước khi cài (mất dữ liệu cục bộ của app cũ).

Bật Bluetooth, cấp quyền Thiết bị ở gần. Android 6–11 cần bật Vị trí và cấp quyền vị trí. Mở app, bấm Bắt đầu quét BLE, giữ màn hình mở. App tự chọn GROUP11_SEMINAR khi có gói hợp lệ. Chạm một thiết bị trong danh sách để chọn thủ công. Đối chiếu số đo với OLED.

Manufacturer 0xFFFF, 6 byte BCD. 00 75 01 00 36 50 tương ứng 75 BPM, 100%, 36.50 °C. FF FF là chưa có số đo. Dữ liệu chỉ dùng cho demo.
