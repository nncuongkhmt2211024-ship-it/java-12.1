import java.util.Scanner;

public class Main {
    private static Staff[] staffList = new Staff[100]; // Mảng chứa tối đa 100 nhân viên
    private static int currentCount = 0; // Đếm số lượng nhân viên hiện tại
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice = 0;
        while (choice != 5) {
            System.out.println("\n=== HỆ THỐNG QUẢN LÝ TRUNG TÂM GIÁO DỤC ===");
            System.out.println("1. Thêm nhân viên mới");
            System.out.println("2. Hiển thị danh sách");
            System.out.println("3. Cập nhật thông tin");
            System.out.println("4. Xóa nhân viên");
            System.out.println("5. Thoát");

            choice = getValidInt("Chọn chức năng (1-5): ");

            switch (choice) {
                case 1:
                    addStaff();
                    break;
                case 2:
                    displayStaff();
                    break;
                case 3:
                    updateStaff();
                    break;
                case 4:
                    deleteStaff();
                    break;
                case 5:
                    System.out.println("Đã thoát chương trình.");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng chọn lại.");
            }
        }
    }

    // --- 1. CHỨC NĂNG THÊM MỚI ---
    private static void addStaff() {
        if (currentCount >= staffList.length) {
            System.out.println("Danh sách đã đầy, không thể thêm mới!");
            return;
        }

        System.out.println("\n-- Chọn loại nhân sự --");
        System.out.println("1. Giảng viên");
        System.out.println("2. Nhân viên hành chính");
        int type = getValidInt("Nhập loại (1 hoặc 2): ");

        if (type != 1 && type != 2) {
            System.out.println("Loại nhân sự không hợp lệ.");
            return;
        }

        int id = getValidInt("Nhập ID: ");
        // Kiểm tra trùng ID
        if (findStaffIndexById(id) != -1) {
            System.out.println("ID đã tồn tại trong hệ thống. Vui lòng thử ID khác.");
            return;
        }

        System.out.print("Nhập tên: ");
        String name = scanner.nextLine();
        double baseSalary = getValidDouble("Nhập lương cơ bản: ");

        if (type == 1) {
            int teachingHours = getValidInt("Nhập số giờ dạy: ");
            staffList[currentCount] = new Lecturer(id, name, baseSalary, teachingHours);
            System.out.println("Đã thêm Giảng viên thành công!");
        } else {
            double bonus = getValidDouble("Nhập tiền thưởng: ");
            staffList[currentCount] = new AdminStaff(id, name, baseSalary, bonus);
            System.out.println("Đã thêm Nhân viên hành chính thành công!");
        }
        currentCount++;
    }

    // --- 2. CHỨC NĂNG HIỂN THỊ (POLYMORPHISM) ---
    private static void displayStaff() {
        if (currentCount == 0) {
            System.out.println("Danh sách trống.");
            return;
        }
        System.out.println("\n--- DANH SÁCH NHÂN SỰ ---");
        for (int i = 0; i < currentCount; i++) {
            System.out.println("---------------------------------------------------------");
            // Tính đa hình: Tự động gọi hàm tính lương của Lecturer hoặc AdminStaff tương ứng
            staffList[i].showInfo();
        }
        System.out.println("---------------------------------------------------------");
    }

    // --- 3. CHỨC NĂNG CẬP NHẬT ---
    private static void updateStaff() {
        int id = getValidInt("Nhập ID nhân viên cần cập nhật: ");
        int index = findStaffIndexById(id);

        if (index == -1) {
            System.out.println("Không tìm thấy nhân viên với ID = " + id);
            return;
        }

        Staff emp = staffList[index];
        System.out.println("Đang cập nhật cho nhân viên: " + emp.name);

        System.out.print("Nhập tên mới (Bỏ qua nếu không đổi): ");
        String newName = scanner.nextLine();
        if (!newName.trim().isEmpty()) {
            emp.setName(newName);
        }

        double newSalary = getValidDouble("Nhập lương cơ bản mới: ");
        emp.setBaseSalary(newSalary);

        // Kiểm tra kiểu bằng instanceof để cập nhật thuộc tính đặc thù
        if (emp instanceof Lecturer) {
            int newHours = getValidInt("Nhập số giờ dạy mới: ");
            ((Lecturer) emp).setTeachingHours(newHours);
        } else if (emp instanceof AdminStaff) {
            double newBonus = getValidDouble("Nhập tiền thưởng mới: ");
            ((AdminStaff) emp).setBonus(newBonus);
        }
        System.out.println("Cập nhật thành công!");
    }

    // --- 4. CHỨC NĂNG XÓA ---
    private static void deleteStaff() {
        int id = getValidInt("Nhập ID nhân viên cần xóa: ");
        int index = findStaffIndexById(id);

        if (index == -1) {
            System.out.println("Không tìm thấy nhân viên với ID = " + id);
            return;
        }

        // Dịch chuyển các phần tử mảng sang trái để lấp khoảng trống
        for (int i = index; i < currentCount - 1; i++) {
            staffList[i] = staffList[i + 1];
        }
        staffList[currentCount - 1] = null; // Xóa phần tử cuối
        currentCount--;
        System.out.println("Xóa thành công nhân viên có ID = " + id);
    }

    // --- CÁC HÀM TIỆN ÍCH ---

    // Hàm tìm vị trí nhân viên trong mảng dựa vào ID
    private static int findStaffIndexById(int id) {
        for (int i = 0; i < currentCount; i++) {
            if (staffList[i].getId() == id) {
                return i;
            }
        }
        return -1;
    }

    // Hàm ép nhập số nguyên an toàn (Tránh crash khi nhập chữ)
    private static int getValidInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng nhập một số nguyên hợp lệ!");
            }
        }
    }

    // Hàm ép nhập số thực an toàn
    private static double getValidDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng nhập một số thực hợp lệ!");
            }
        }
    }
}