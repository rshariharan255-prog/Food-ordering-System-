/*import java.util.*;
public class Order {
    private Map<Item, Integer> orderItems = new LinkedHashMap<>();
    public void addItem(Item item, int quantity) {
        orderItems.put(item, orderItems.getOrDefault(item, 0) + quantity);
    }
    public void showOrder() {
        double total = 0;
        System.out.println("\nYour Order:");
        for (Map.Entry<Item, Integer> entry : orderItems.entrySet()) {
            Item item = entry.getKey();
            int qty = entry.getValue();
            double cost = item.getPrice() * qty;
            System.out.println(item.getName() + " x " + qty + " = ₹" + cost);
            total += cost;
        }
        System.out.println("Total Amount: ₹" + total);
    }
}*/
import java.util.*;

// Abstract base class for abstraction
abstract class OrderBase {
    protected Map<Item, Integer> orderItems = new LinkedHashMap<>();

    public void addItem(Item item, int quantity) {
        orderItems.put(item, orderItems.getOrDefault(item, 0) + quantity);
    }

    public abstract double calculatePrice();
    public abstract void showOrder();
}

// Concrete subclas
public class Order extends OrderBase {
    @Override
    public double calculatePrice() {
        double total = 0;
        for (Map.Entry<Item, Integer> entry : orderItems.entrySet()) {
            total += entry.getKey().getPrice() * entry.getValue();
        }
        return total;
    }

    @Override
    public void showOrder() {
        System.out.println("\n🧾 Your Order Summary:");
        for (Map.Entry<Item, Integer> entry : orderItems.entrySet()) {
            Item item = entry.getKey();
            int qty = entry.getValue();
            double cost = item.getPrice() * qty;
            System.out.println(item.getName() + " x " + qty + " = ₹" + cost);
        }
        System.out.println("Total Amount: ₹" + calculatePrice());
    }
}
