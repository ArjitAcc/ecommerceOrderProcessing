package ecommerceOrderProcessing.lib;

import ecommerceOrderProcessing.Order;

public class Validate{
    public static void validateOrder(Order order) throws Exception {
        if (order.getAmount() <= 0) {
            throw new Exception(
                "Invalid amount for account " + order.getOrderId()
                + ": " + order.getAmount()
            );
        }
    }
}