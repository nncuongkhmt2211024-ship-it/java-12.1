public class AdminStaff extends Staff implements ICapability {
    private double bonus;

    public AdminStaff(int id, String name, double baseSalary, double bonus) {
        super(id, name, baseSalary);
        this.bonus = bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    @Override
    public double calculateTotalSalary() {
        return baseSalary + bonus;
    }

    @Override
    public String checkPerformance() {
        return bonus > 2000000 ? "Nhân viên Xuất sắc" : "Nhân viên Tiêu chuẩn";
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.printf("   -> [Hành chính] Thưởng: %,.0f | Tổng lương: %,.0f VND | Đánh giá: %s\n",
                bonus, calculateTotalSalary(), checkPerformance());
    }
}