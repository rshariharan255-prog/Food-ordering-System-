/*import java.util.Scanner;

// ✅ Custom exception for invalid menu choice
class InvalidItemIdException extends Exception {
    public InvalidItemIdException(String message) {
        super(message);
    }
}

// ✅ Custom exception for invalid quantity
class InvalidQuantityException extends Exception {
    public InvalidQuantityException(String message) {
        super(message);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Menu restaurant = new Menu();
        Order order = new Order();
        int choice;

        System.out.println("Welcome to Nimmy's Restaurant ");
        while (true) {
            restaurant.displayMenu();
            System.out.print("Enter item ID to order: ");

            try {
                choice = sc.nextInt();

                if (choice == 0) {
                    break;  // exit program
                }

                // ✅ Check if ID is valid
                if (choice < 1 || choice >5) {
                    throw new InvalidItemIdException("❌ Please enter between 1 - 6.");
                }

                Item selected = restaurant.getItemById(choice);

                if (selected != null) {
                    System.out.print("Enter quantity: ");
                    int qty = sc.nextInt();

                    if (qty <= 0) {
                        throw new InvalidQuantityException("❌ Stock out.");
                    }
                    order.addItem(selected, qty);

                    // ✅ Show cost immediately
                    double cost = selected.getPrice() * qty;
                    System.out.println("Added to order: " + selected.getName());
                    System.out.println("Quantity: " + qty);
                    System.out.println("Total: " + cost);
                }
            } 
            catch (InvalidItemIdException | InvalidQuantityException e) {
                System.out.println(e.getMessage());
            }
            catch (Exception e) {
                System.out.println("⚠️ Invalid input. Please try again.");
                sc.nextLine(); // clear buffer
            }
        }

        order.showOrder();
        System.out.println("🙏 Thank you for ordering! Visit again.");
        sc.close();
    }
}*/
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Menu menu = new Menu();
        Order order = new Order();

        while (true) {
            menu.displayMenu();
            System.out.print("\nEnter item ID to order: ");
            int id = sc.nextInt();
            sc.nextLine(); // clear buffer

            if (id == 0) {
                break;
            }

            Item selectedItem = menu.getItemById(id);
            if (selectedItem == null) {
                System.out.println("Invalid item ID. Try again.");
                continue;
            }

            List<String> varieties = menu.getVarietiesForItem(selectedItem);
            if (!varieties.isEmpty()) {
                System.out.println("\nAvailable varieties for " + selectedItem.getName() + ":");
                for (int i = 0; i < varieties.size(); i++) {
                    String v = varieties.get(i);
                    System.out.println((i + 1) + ". " + v + " - ₹" + menu.getVarietyPrice(v));
                }

                System.out.print("Choose a variety number: ");
                int varietyChoice = sc.nextInt();
                sc.nextLine();

                if (varietyChoice < 1 || varietyChoice > varieties.size()) {
                    System.out.println("Invalid variety choice. Try again.");
                    continue;
                }

                String chosenVariety = varieties.get(varietyChoice - 1);
                double varietyPrice = menu.getVarietyPrice(chosenVariety);

                System.out.print("Enter quantity: ");
                int quantity = sc.nextInt();
                sc.nextLine();

                // Create a new temporary item with the variety price
                Item orderItem = new Item(selectedItem.getId(), selectedItem.getName() + " - " + chosenVariety, varietyPrice);
                order.addItem(orderItem, quantity);

                System.out.println("✅ Added " + quantity + " x " + orderItem.getName() + " to your order.");
                System.out.println("Subtotal: ₹" + (varietyPrice * quantity));
                System.out.println("Current Total: ₹" + order.calculatePrice());
            } else {
                System.out.print("Enter quantity: ");
                int quantity = sc.nextInt();
                sc.nextLine();

                order.addItem(selectedItem, quantity);
                System.out.println("✅ Added " + quantity + selectedItem.getName() + " to your order.");
                System.out.println("Subtotal: ₹" + (selectedItem.getPrice() * quantity));
                System.out.println("Current Total: ₹" + order.calculatePrice());
            }
        }

        order.showOrder();
        System.out.println("\nThank you for visiting Nimmy's Restaurant!");
        sc.close();
    }
}
