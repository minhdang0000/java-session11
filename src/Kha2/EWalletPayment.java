package Kha2;

public class EWalletPayment extends Payment implements Refundable{

    public EWalletPayment(double amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.println("Thực hiện thanh toán bằng Ví điện tử.");
    }

    @Override
    public void refund() {
        System.out.println("Đang hoàn tiền lại vào Ví điện tử...");
    }
}
