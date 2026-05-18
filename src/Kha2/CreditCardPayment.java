package Kha2;

public class CreditCardPayment extends Payment implements Refundable{

    public CreditCardPayment(double amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.println("Thực hiện thanh toán bằng Thẻ tín dụng.");
    }

    @Override
    public void refund() {
        System.out.println("Đang hoàn tiền lại vào Thẻ tín dụng...");
    }
}
