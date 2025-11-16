/*public class Item {
    private int id;
    private String name;
    private double price;

    public Item(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }

    public void displayItem() {
        System.out.println(id + ". " + name + " - ₹" + price);
    }
}
*/
public class Item {
    private int id;
    private String name;
    private double price;

    public Item(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }

    // Polymorphic method (will be overridden)
    public void showVarieties() {
        System.out.println("No specific varieties for this item.");
    }

    // Optional polymorphic method for detailed info
    public void displayItemDetails() {
        System.out.println(name + " - ₹" + price);
    }
}

// 🍕 Pizza subclass
class Pizza extends Item {
    public Pizza(int id, String name, double price) {
        super(id, name, price);
    }
    @Override
    public void showVarieties() {
        System.out.println("Pizza Varieties: Margherita, Paneer Tikka, Farmhouse, Cheese Burst");
    }
}

// 🍔 Burger subclass
class Burger extends Item {
    public Burger(int id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public void showVarieties() {
        System.out.println("Burger Varieties: Veg, Cheese, Double Patty, Crispy Corn");
    }
}

// 🥤 Drink subclass
class Drink extends Item {
    public Drink(int id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public void showVarieties() {
        System.out.println("Drink Varieties: Coke, Pepsi, Cold Coffee, Milkshake");
    }
}
class Compliment extends Item {
    public Compliment(int id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public void showVarieties() {
        System.out.println("compliment verities: Beda,Vethalai,tea");
    }

}
