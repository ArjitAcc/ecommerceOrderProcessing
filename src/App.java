import ecommerceOrderProcessing.Order;
import ecommerceOrderProcessing.lib.Validate;

import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class App{
    public static void main(String[] args){
        List<Order> orders = new ArrayList<>();
        orders.add(new Order(1, "Arjit", "Electronics", 12000));
        orders.add(new Order(2, "Rahul", "Clothing", 2500));
        orders.add(new Order(3, "Priya", "Grocery", 800));
        orders.add(new Order(4, "Ankit", "Electronics", 7000));
        orders.add(new Order(5, "Neha", "Clothing", 3200));
        orders.add(new Order(6, "Rohit", "Grocery", 1200));
        orders.add(new Order(7, "Aman", "Electronics", 9500));
        orders.add(new Order(8, "Sneha", "Clothing", 4500));
        orders.add(new Order(9, "Karan", "Grocery", 1500));
        orders.add(new Order(10, "Pooja", "Electronics", 3000));
        orders.add(new Order(11, "Vikas", "Clothing", 5500));
        orders.add(new Order(12, "Riya", "Grocery", 900));
        orders.add(new Order(13, "Sahil", "Electronics", 15000));
        orders.add(new Order(14, "Megha", "Clothing", 2800));
        orders.add(new Order(15, "Dev", "Grocery", 1100));
        List<Order> validOrder = new ArrayList<>();
        for(Order order : orders){
            try {
                Validate.validateOrder(order);
                validOrder.add(order);
            } catch (Exception e) {
                System.out.println("Skipped: " + e.getMessage());
            }
        }

        double totalRevenue = validOrder.stream()
                .mapToDouble(o -> o.getAmount()).sum();

        List<Order> topThree = validOrder.stream()
                .sorted(Comparator.comparingDouble(o -> o.getAmount()))
                .toList().reversed().stream().limit(3).toList();

        Map<String, List<Order>> groupedOrder = validOrder.stream()
                .collect(Collectors.groupingBy(o -> o.getCategory()));

        Map<String, Double> groupedOrderAverage = validOrder.stream()
                .collect(Collectors.groupingBy(o -> o.getCategory(),
                        Collectors.averagingDouble(o -> o.getAmount())));

        Map<Boolean, List<Order>> groupedPartition = validOrder.stream()
                .collect(Collectors.partitioningBy(o -> o.getAmount() > 5000));


        System.out.println("Total Revenue:");
        System.out.println(totalRevenue);

        System.out.println("Top 3 Highest Orders:");
        topThree.forEach(o -> System.out.println(o.getOrderId()));

        System.out.println("Orders Grouped By Category:");
        groupedOrder.forEach((category, orderList) -> {
            System.out.println(category + ":");
            orderList.forEach(o -> System.out.println(o.getOrderId()));
        });

        System.out.println("Average Order Value Per Category:");
        groupedOrderAverage.forEach((category, avg) ->
                System.out.println(category + " -> " + avg));

        System.out.println("\nHigh Value Orders (>5000):");
        groupedPartition.get(true).forEach(o -> System.out.println(o.getOrderId()));

        System.out.println("\nNormal Orders (<=5000):");
        groupedPartition.get(false).forEach(o -> System.out.println(o.getOrderId()));
    }
}