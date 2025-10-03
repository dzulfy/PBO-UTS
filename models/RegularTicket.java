package models;

public class RegularTicket extends Ticket {

    public RegularTicket(Customer customer, Event event, int quantity) {
        super(customer, event, quantity);
    }

    @Override
    public double getTotalPrice() {
        return event.getPrice() * quantity;
    }
}
