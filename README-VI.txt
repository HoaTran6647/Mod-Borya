MIMICHAT ULTIMATE 2.1.0
Minecraft 1.21.1 | Fabric | Java 21

ĐÂY LÀ BẢN GỘP
- MimiChat (Mod-Bo): hội thoại từ tài nguyên mcfriend, WheelAsk/WheelPick, tác vụ và dẫn đường.
- MimiChat Natural (Mod-Borya-V3): trí nhớ JSON, quan hệ, tâm trạng, nhật ký ngày/biome và hội thoại tự nhiên.
- BoryaTaskController: quản lý FOLLOW/GUIDE/WORK ở phía server.
- Một luồng chat trung tâm: Natural xử lý trước, câu chưa xử lý mới chuyển cho MimiChat; không còn PhaseOrdering giữa hai mod.
- BoryaShelterMixin: khi trời mưa, tạm bỏ qua Shelter.tick của mcfriend nếu Borya đang có lệnh FOLLOW/GUIDE/WORK chủ động.

CÁCH BUILD
1. Tạo repository GitHub mới, ví dụ MimiChat-Ultimate.
2. Giải nén ZIP và tải TOÀN BỘ NỘI DUNG bên trong thư mục MimiChat-Ultimate lên thư mục gốc repository.
3. Push lên nhánh main/master hoặc mở Actions và chạy workflow Build MimiChat Ultimate.
4. Tải artifact MimiChat-Ultimate-2.1.0. File runtime dự kiến: mimichat-ultimate-2.1.0.jar.

MÔI TRƯỜNG
- Java 21
- Minecraft 1.21.1
- Fabric Loader 0.17.2 trở lên
- Fabric API cho 1.21.1
- mcfriend 1.5.1 trở lên

LƯU Ý
- Xóa hai JAR addon cũ mimi-chat-addon và mimichat-natural trước khi cài JAR mới để tránh đăng ký chat trùng.
- Không xóa mod gốc mcfriend. JAR mới là addon phụ thuộc mcfriend, không nhúng mcfriend vào trong.
- Bộ nhớ lưu tại config/mimichat-borya-memory.json.
- Lệnh WORK giữ quyền ưu tiên tối đa 120 giây; FOLLOW/GUIDE duy trì đến khi dừng, hoàn thành hoặc phiên bị hủy.
- Mixin chỉ vô hiệu hóa Shelter.tick khi đang mưa và có lệnh chủ động. Không tắt toàn bộ AI của Borya.

GOOGLE MAVEN CENTRAL MIRROR
https://maven-central.storage-download.googleapis.com/maven2/
Đã đặt ở vị trí đầu tiên trong repositories của build.gradle và pluginManagement repositories của settings.gradle.

Do môi trường tạo ZIP hiện tại không có kết nối DNS tới máy chủ Gradle, bản ZIP đã được kiểm tra cấu trúc/JSON và mã nguồn ở mức tĩnh nhưng chưa thể xác nhận build Gradle thực tế tại đây. GitHub Actions sẽ thực hiện bước biên dịch đầy đủ sau khi bạn push repository.

THAY ĐỔI 2.1.0
- Đăng ký Mixin đúng trong fabric.mod.json và mimichat.mixins.json.
- Thay Reflection xóa Goal bằng Mixin tạm bỏ qua Shelter.tick khi trời mưa và Borya đang có nhiệm vụ ưu tiên. Goal trú mưa không bị xóa; tự hoạt động lại khi điều kiện không còn đúng.
- FOLLOW chỉ dịch chuyển khi tìm được vị trí khô, có nền, đủ khoảng trống và không va chạm; nếu không tìm được, Borya tiếp tục đi bằng navigation.
- Khi có nhiều Borya ở gần, chọn cá thể gần người chơi nhất.
- Thành tựu chỉ được ghi nhận sau khi tìm thấy Borya, tránh mất thông báo khi Borya ở quá xa.
- Phiên bản mod được lấy từ gradle.properties để tránh lệch version giữa Gradle và fabric.mod.json.

GIỚI HẠN CẦN BIẾT
- WORK trong controller là phiên ưu tiên cho tác vụ WheelPick của mcfriend, không phải hệ thống tự động khai thác/xây dựng do controller tự thực hiện.
- Mixin được viết theo API của mcfriend 1.5.1 bạn cung cấp. Nếu bản Việt hóa thay đổi class/method ngoài JAR đã gửi, cần kiểm tra lại.
- Chưa chạy được Gradle build trong môi trường này do không phân giải được máy chủ tải Gradle. Cần để GitHub Actions build xác nhận biên dịch.
