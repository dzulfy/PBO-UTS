package services;

public class CreditCardPayment implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Pembayaran Kartu Kredit sebesar Rp " + amount + " berhasil!");
    }
}
