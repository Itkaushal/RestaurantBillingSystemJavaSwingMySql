package model;

import java.util.ArrayList;
import java.util.List;

public class Bill {

    private int id;

    private double subtotal;

    private double gst;

    private double total;

    private List<OrderItem> items =
            new ArrayList<>();

    public Bill() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double getGst() {
        return gst;
    }

    public double getTotal() {
        return total;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void addItem(OrderItem item) {

        items.add(item);

        calculateTotal();
    }

    public void calculateTotal() {

        subtotal = 0;

        for(OrderItem item : items) {

            subtotal += item.getAmount();
        }

        gst = subtotal * 0.05;

        total = subtotal + gst;
    }
}