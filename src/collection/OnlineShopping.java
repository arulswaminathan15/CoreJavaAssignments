package collection;

import java.util.*;

class Order {

    int orderId;
    int customerId;
    String productName;
    int productId;
    int priority;

    Order(int orderId, int customerId,
          String productName, int productId, int priority) {

        this.orderId = orderId;
        this.customerId = customerId;
        this.productName = productName;
        this.productId = productId;
        this.priority = priority;
    }

    public String toString() {

        return "Order ID: " + orderId +
               ", Customer ID: " + customerId +
               ", Product: " + productName +
               ", Product ID: " + productId +
               ", Priority: " + priority;
    }
}

public class OnlineShopping {

    public static void main(String[] args) {

        ArrayList<Order> orders = new ArrayList<>();

        Deque<Order> pendingOrders = new ArrayDeque<>();

        HashMap<Integer, Order> orderMap = new HashMap<>();

        PriorityQueue<Order> priorityOrders =
                new PriorityQueue<>(
                    Comparator.comparingInt(o -> o.priority)
                );

        HashSet<Integer> customerIds = new HashSet<>();

        Stack<Order> cancelledOrders = new Stack<>();

        TreeSet<Integer> productIds = new TreeSet<>();

        TreeMap<Integer, Order> sortedOrders = new TreeMap<>();

        Order o1 = new Order(103, 501, "Laptop", 3003, 2);
        Order o2 = new Order(101, 502, "Mobile", 3001, 1);
        Order o3 = new Order(102, 503, "Headphones", 3002, 3);

        Order[] records = {o1, o2, o3};

        for (Order o : records) {

            orders.add(o);
            pendingOrders.addLast(o);
            orderMap.put(o.orderId, o);
            priorityOrders.add(o);
            customerIds.add(o.customerId);
            productIds.add(o.productId);
            sortedOrders.put(o.orderId, o);
        }

        Order cancelled = pendingOrders.removeLast();
        cancelledOrders.push(cancelled);

        System.out.println("1. All Customer Orders:");

        for (Order o : orders) {
            System.out.println(o);
        }

        System.out.println("\n2. Pending Orders:");

        for (Order o : pendingOrders) {
            System.out.println(o.orderId);
        }

        System.out.println("\n3. Order Details:");
        System.out.println(orderMap);

        System.out.println("\n4. Priority Order Processing:");

        while (!priorityOrders.isEmpty()) {
            System.out.println(priorityOrders.poll());
        }

        System.out.println("\n5. Unique Customer IDs:");
        System.out.println(customerIds);

        System.out.println("\n6. Recently Cancelled Order:");
        System.out.println(cancelledOrders.peek());

        System.out.println("\n7. Sorted Product IDs:");
        System.out.println(productIds);

        System.out.println("\n8. Orders Sorted by Order ID:");

        for (Map.Entry<Integer, Order> entry : sortedOrders.entrySet()) {
            System.out.println(entry.getValue());
        }
    }
}
