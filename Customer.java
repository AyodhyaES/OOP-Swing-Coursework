package model;

import java.util.ArrayList;
import java.util.List;

public class Customer {

    private String customerId;
    private String customerName;
    private List<Order> orders;
    private double totalPurchase;

    public Customer(String customerId, String customerName) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.orders = new ArrayList<>();
        this.totalPurchase = 0.0;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void addOrder(Order order) {
        this.orders.add(order);
        this.totalPurchase += order.getNetTotal();
    }

    public double getTotalPurchase() {
        return totalPurchase;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "customerId='" + customerId + '\'' +
                ", customerName='" + customerName + '\'' +
                ", totalPurchase=" + totalPurchase +
                '}';
    }
}