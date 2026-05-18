package Gioi1;

public class Main {
    public static void main(String[] args) {
        Employee[] employees = new Employee[4];
        employees[0] = new FullTimeEmployee(1,"Nguyen Van A",50000000);
        employees[1] = new PartTimeEmployee(2,"Nguyen Van B", 100000,50);
        employees[2] = new FullTimeEmployee(3,"Nguyen Van C",40000000);
        employees[3] = new PartTimeEmployee(4,"Nguyen Van D",200000,100);
        for (Employee e : employees) {
            System.out.println("-------------------------------------------------");
            e.showInfo();
            System.out.println("Lương nhận được: " + e.calculateSalary());
            if(e instanceof BonusEligible) {
                System.out.println("Tiền thưởng: " + ((BonusEligible) e).calculateBonus());
            }else{
                System.out.println("Không có thưởng");
            }
        }
        System.out.println("-------------------------------------------------");
    }
}
