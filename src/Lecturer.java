public class Lecturer extends Staff implements ICapability {
    private int teachingHours;

    public Lecturer(int id, String name, double baseSalary, int teachingHours) {
        super(id, name, baseSalary);
        this.teachingHours = teachingHours;
    }

    public void setTeachingHours(int teachingHours) {
        this.teachingHours = teachingHours;
    }

    @Override
    public double calculateTotalSalary() {
        return baseSalary + (teachingHours * 200000.0);
    }

    @Override
    public String checkPerformance() {
        return teachingHours > 50 ? "Giảng viên Xuất sắc" : "Giảng viên Tiêu chuẩn";
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.printf("   -> [Giảng viên] Giờ dạy: %d | Tổng lương: %,.0f VND | Đánh giá: %s\n",
                teachingHours, calculateTotalSalary(), checkPerformance());
    }
}