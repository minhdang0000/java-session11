package Kha2;

public class Main {
    public static void main(String[] args) {
        Payment[] payments = new Payment[3];
        payments[0] = new CashPayment(150);
        payments[1] = new CreditCardPayment(500.5);
        payments[2] = new EWalletPayment(200);
        for (Payment payment : payments) {
            payment.printAmount();
            payment.pay();
            if(payment instanceof Refundable){
                ((Refundable) payment).refund();
            }
            System.out.println("-------------------------------");
        }
    }
}
