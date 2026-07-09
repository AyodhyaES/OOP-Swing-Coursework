package controller;

import model.Customer;
import model.Order;
import model.OrderStatus;

import java.util.ArrayList;
import java.util.List;

public class BurgerShopController {

    private List<Order> orders;
    private int orderCounter;
    private int customerCounter;

    public BurgerShopController() {
        this.orders = new ArrayList<>();
        this.orderCounter = 0;
        this.customerCounter = 0;
    }

    // ---------- Order ID Generation (O001, O002, ...) ----------
    public String generateOrderId() {
        orderCounter++;
        return String.format("O%03d", orderCounter);
    }

    // ---------- Customer ID Generation (C001, C002, ...) ----------
    public String generateCustomerId() {
        customerCounter++;
        return String.format("C%03d", customerCounter);
    }

    // ---------- 01. Place Order ----------
    public Order placeOrder(String customerName, int burgerQuantity) {
        String orderId = generateOrderId();
        String customerId = generateCustomerId();
        Order order = new Order(orderId, customerId, customerName,
                burgerQuantity, OrderStatus.PREPARING);
        orders.add(order);
        return order;
    }

    // ---------- 02. Search Best Customer (descending by total purchase) ----------
    public List<Customer> getBestCustomers() {
        List<Customer> customers = buildCustomerList();
        customers.sort((c1, c2) -> Double.compare(c2.getTotalPurchase(), c1.getTotalPurchase()));
        return customers;
    }

    // ---------- 03. Search Order by Order ID ----------
    public Order searchOrder(String orderId) {
        for (Order order : orders) {
            if (order.getOrderId().equalsIgnoreCase(orderId)) {
                return order;
            }
        }
        return null;
    }

    // ---------- 04. Search Customer by Customer ID ----------
    public Customer searchCustomer(String customerId) {
        Customer customer = null;
        for (Order order : orders) {
            if (order.getCustomerId().equalsIgnoreCase(customerId)) {
                if (customer == null) {
                    customer = new Customer(order.getCustomerId(), order.getCustomerName());
                }
                customer.addOrder(order);
            }
        }
        return customer;
    }

    // ---------- 05. View Orders by Status ----------
    public List<Order> getOrdersByStatus(OrderStatus status) {
        List<Order> filtered = new ArrayList<>();
        for (Order order : orders) {
            if (order.getOrderStatus() == status) {
                filtered.add(order);
            }
        }
        return filtered;
    }

    // ---------- 06a. Update Order Quantity ----------
    public boolean updateOrderQuantity(String orderId, int newQuantity) {
        Order order = searchOrder(orderId);
        if (order != null && order.getOrderStatus() == OrderStatus.PREPARING) {
            order.setBurgerQuantity(newQuantity);
            return true;
        }
        return false;
    }

    // ---------- 06b. Update Order Status ----------
    public boolean updateOrderStatus(String orderId, OrderStatus newStatus) {
        Order order = searchOrder(orderId);
        if (order != null && order.getOrderStatus() == OrderStatus.PREPARING) {
            order.setOrderStatus(newStatus);
            return true;
        }
        return false;
    }

    // ---------- Helper: Build Customer List from Orders ----------
    private List<Customer> buildCustomerList() {
        List<Customer> customers = new ArrayList<>();
        for (Order order : orders) {
            boolean found = false;
            for (Customer customer : customers) {
                if (customer.getCustomerId().equals(order.getCustomerId())) {
                    customer.addOrder(order);
                    found = true;
                    break;
                }
            }
            if (!found) {
                Customer customer = new Customer(order.getCustomerId(), order.getCustomerName());
                customer.addOrder(order);
                customers.add(customer);
            }
        }
        return customers;
    }

    // ---------- Check if Order ID exists ----------
    public boolean isOrderIdExists(String orderId) {
        return searchOrder(orderId) != null;
    }
}