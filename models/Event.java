package models;

public class Event {
    private String name;
    private double price;

    public Event(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return name + " - Rp " + price;
    }
}
