package services;

public class CashPayment implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Pembayaran Tunai sebesar Rp " + amount + " berhasil!");
    }
}
