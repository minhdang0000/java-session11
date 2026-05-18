package Kha2;

public abstract class Payment {
    private double amount;

    public Payment(double amount) {
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
    public abstract void pay();
    void printAmount() {
        System.out.println("Số tiền giao dịch: " + amount);
    }
}
