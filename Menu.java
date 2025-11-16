/*import java.util.*;
public class Menu {
    private List<Item>menu = new ArrayList<>();

    public Menu() {
        menu.add(new Item(1, "Idly", 10));
        menu.add(new Item(2, "Dosa", 20));
        menu.add(new Item(3, "Poori", 25));
        menu.add(new Item(4, "Vada", 12));
        menu.add(new Item(5, "Pongal", 30));
        menu.add(new Item(6, "parota", 10));
    }
    public void displayMenu() {
        System.out.println("----- MENU -----");
        for (Item item : menu) {
            item.displayItem();
        }
    }
    public Item getItemById(int id) {
        for (Item Item : menu) {
            if (Item.getId() == id) {
                return Item;
            }
        }
        return null;
    }
}*/
import java.util.*;

public class Menu {
    private List<Item> items = new ArrayList<>();
    private Map<String, List<String>> itemVarieties = new HashMap<>();
    private Map<String, Double> varietyPrices = new HashMap<>();

    public Menu() {
        // Polymorphic items
        items.add(new Pizza(1, "Pizza", 250));
        items.add(new Burger(2, "Burger", 150));
        items.add(new Drink(3, "Drink", 80));
        items.add(new Item(4, "Pasta", 180));
        items.add(new Item(5, "French Fries", 120));

        // Varieties
        itemVarieties.put("Pizza", Arrays.asList("Margherita", "Paneer Tikka", "Farmhouse", "Cheese Burst"));
        itemVarieties.put("Burger", Arrays.asList("Veg", "Cheese", "Double Patty", "Crispy Corn"));
        itemVarieties.put("Drink", Arrays.asList("Coke", "Pepsi", "Cold Coffee", "Milkshake"));
        itemVarieties.put("Compliment", Arrays.asList("Beda", "Vethalai", "Tea"));

        // Prices for Pizza varieties
        varietyPrices.put("Margherita", 250.0);
        varietyPrices.put("Paneer Tikka", 280.0);
        varietyPrices.put("Farmhouse", 300.0);
        varietyPrices.put("Cheese Burst", 320.0);

        // Burger varieties
        varietyPrices.put("Veg", 150.0);
        varietyPrices.put("Cheese", 170.0);
        varietyPrices.put("Double Patty", 190.0);
        varietyPrices.put("Crispy Corn", 200.0);

        // Drink varieties
        varietyPrices.put("Coke", 80.0);
        varietyPrices.put("Pepsi", 80.0);
        varietyPrices.put("Cold Coffee", 100.0);
        varietyPrices.put("Milkshake", 120.0);
    }

    public void displayMenu() {
        System.out.println("\n🍴 MENU CARD");
        for (Item item : items) {
            item.displayItemDetails();
        }
        System.out.println("Enter 0 to exit.");
    }

    public Item getItemById(int id) {
        for (Item item : items) {
            if (item.getId() == id)
                return item;
        }
        return null;
    }

    public List<String> getVarietiesForItem(Item item) {
        return itemVarieties.getOrDefault(item.getName(), new ArrayList<>());
    }

    public double getVarietyPrice(String variety) {
        return varietyPrices.getOrDefault(variety, 0.0);
    }
}
