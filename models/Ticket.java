package models;

public abstract class Ticket {
    protected Customer customer;
    protected Event event;
    protected int quantity;

    public Ticket(Customer customer, Event event, int quantity) {
        this.customer = customer;
        this.event = event;
        this.quantity = quantity;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Event getEvent() {
        return event;
    }

    public int getQuantity() {
        return quantity;
    }

    public abstract double getTotalPrice();

    @Override
    public String toString() {
        return "Nama Customer : " + customer +
               "\nEvent         : " + event.getName() +
               "\nJumlah Tiket  : " + quantity +
               "\nTotal Harga   : Rp " + getTotalPrice();
    }
}
