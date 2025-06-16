//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.*;

class Item {
    private int id;
    private String name;
    private int quantity;
    private double price;

    public Item(int id, String name, int quantity, double price) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    // Getters and Setters
    public int getId() { return id; }
    public String getName() { return name; }
    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }

    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Quantity: " + quantity + ", Price: ₹" + price;
    }
}

public class InventoryManagementSystem {
    private static Map<Integer, Item> inventory = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);
    private static int idCounter = 1;

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== Inventory Management System =====");
            System.out.println("1. Add Item");
            System.out.println("2. Remove Item");
            System.out.println("3. Update Item");
            System.out.println("4. Display Inventory");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();

            switch(choice) {
                case 1: addItem(); break;
                case 2: removeItem(); break;
                case 3: updateItem(); break;
                case 4: displayInventory(); break;
                case 5: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice. Try again.");
            }
        } while(choice != 5);
    }

    private static void addItem() {
        System.out.print("Enter item name: ");
        scanner.nextLine(); // consume newline
        String name = scanner.nextLine();

        System.out.print("Enter quantity: ");
        int quantity = scanner.nextInt();

        System.out.print("Enter price: ");
        double price = scanner.nextDouble();

        Item item = new Item(idCounter++, name, quantity, price);
        inventory.put(item.getId(), item);
        System.out.println("Item added successfully.");
    }

    private static void removeItem() {
        System.out.print("Enter item ID to remove: ");
        int id = scanner.nextInt();

        if (inventory.containsKey(id)) {
            inventory.remove(id);
            System.out.println("Item removed successfully.");
        } else {
            System.out.println("Item not found.");
        }
    }

    private static void updateItem() {
        System.out.print("Enter item ID to update: ");
        int id = scanner.nextInt();

        if (inventory.containsKey(id)) {
            Item item = inventory.get(id);

            System.out.print("Enter new quantity: ");
            int quantity = scanner.nextInt();

            System.out.print("Enter new price: ");
            double price = scanner.nextDouble();

            item.setQuantity(quantity);
            item.setPrice(price);

            System.out.println("Item updated successfully.");
        } else {
            System.out.println("Item not found.");
        }
    }

    private static void displayInventory() {
        if (inventory.isEmpty()) {
            System.out.println("Inventory is empty.");
        } else {
            System.out.println("\nCurrent Inventory:");
            for (Item item : inventory.values()) {
                System.out.println(item);
            }
        }
    }
}
