package Gioi1;

public class FullTimeEmployee extends Employee implements BonusEligible {
    private double baseSalary;

    public FullTimeEmployee(int id, String name, double baseSalary) {
        super(id, name);
        this.baseSalary = baseSalary;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }

    @Override
    public double calculateSalary() {
        return baseSalary;
    }

    @Override
    public double calculateBonus() {
        return baseSalary*0.1;
    }
    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Loại nhân viên: Full-time");
        System.out.println("Base salary: " + calculateSalary());
        System.out.println("Bonus salary: " + calculateBonus());
    }
}
