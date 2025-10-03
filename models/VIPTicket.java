package models;

public class VIPTicket extends Ticket {

    public VIPTicket(Customer customer, Event event, int quantity) {
        super(customer, event, quantity);
    }

    @Override
    public double getTotalPrice() {
        return (event.getPrice() * quantity) * 1.2;
    }
}
