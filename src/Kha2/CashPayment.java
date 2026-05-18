package Kha2;

public class CashPayment extends Payment{

    public CashPayment(double amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.println("Thực hiện thanh toán bằng Tiền mặt.");
    }
}
