package ecommerceOrderProcessing;

public class Order {

    private int orderId;

    private String customer;

    private String category;

    private double amount;


    public Order(int orderId, String customer, String category, double amount) {
        this.orderId = orderId;
        this.customer = customer;
        this.category = category;
        this.amount = amount;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomer() {
        return customer;
    }

    public String getCategory() {
        return category;
    }

    public double getAmount() {
        return amount;
    }
}