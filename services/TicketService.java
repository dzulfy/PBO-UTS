package services;

import java.util.ArrayList;
import models.Customer;
import models.Event;

public class TicketService {
    private ArrayList<Customer> customers = new ArrayList<>();
    private ArrayList<Event> events = new ArrayList<>();

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public void addEvent(Event event) {
        events.add(event);
    }

    public ArrayList<Customer> getCustomers() {
        return customers;
    }

    public ArrayList<Event> getEvents() {
        return events;
    }

    public void listCustomers() {
        System.out.println("===== DAFTAR CUSTOMER =====");
        for (int i = 0; i < customers.size(); i++) {
            System.out.println((i+1) + ". " + customers.get(i));
        }
    }

    public void listEvents() {
        System.out.println("===== DAFTAR EVENT =====");
        for (int i = 0; i < events.size(); i++) {
            System.out.println((i+1) + ". " + events.get(i));
        }
    }
}
