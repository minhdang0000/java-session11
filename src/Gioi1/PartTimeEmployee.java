package Gioi1;

public class PartTimeEmployee extends Employee{
    private double hourlyRate;
    private int workingHour;

    public PartTimeEmployee(int id, String name, double hourlyRate, int workingHour) {
        super(id, name);
        this.hourlyRate = hourlyRate;
        this.workingHour = workingHour;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    public int getWorkingHour() {
        return workingHour;
    }

    public void setWorkingHour(int workingHour) {
        this.workingHour = workingHour;
    }

    @Override
    public double calculateSalary() {
        return workingHour * hourlyRate;
    }
    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Loại nhân viên: Part-time");
        System.out.println("Hourly rate: " + hourlyRate);
        System.out.println("Working hour: " + workingHour);
        System.out.println("Salary: " + calculateSalary());
    }
}
