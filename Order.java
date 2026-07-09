package model;

public class Order {

    private String orderId;
    private String customerId;
    private String customerName;
    private int burgerQuantity;
    private OrderStatus orderStatus;
    private double netTotal;
    public static final double BURGER_PRICE = 500.00;

    public Order(String orderId, String customerId, String customerName,
                 int burgerQuantity, OrderStatus orderStatus) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.customerName = customerName;
        this.burgerQuantity = burgerQuantity;
        this.orderStatus = orderStatus;
        this.netTotal = burgerQuantity * BURGER_PRICE;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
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

    public int getBurgerQuantity() {
        return burgerQuantity;
    }

    public void setBurgerQuantity(int burgerQuantity) {
        this.burgerQuantity = burgerQuantity;
        this.netTotal = burgerQuantity * BURGER_PRICE;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }

    public double getNetTotal() {
        return netTotal;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId='" + orderId + '\'' +
                ", customerId='" + customerId + '\'' +
                ", customerName='" + customerName + '\'' +
                ", burgerQuantity=" + burgerQuantity +
                ", orderStatus=" + orderStatus +
                ", netTotal=" + netTotal +
                '}';
    }
}