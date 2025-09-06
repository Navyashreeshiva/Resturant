import java.util.*;

class MenuItem {
    String name;
    double price;

    MenuItem(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

class Order {
    MenuItem item;
    int quantity;

    Order(MenuItem item, int quantity) {
        this.item = item;
        this.quantity = quantity;
    }

    double getTotal() {
        return item.price * quantity;
    }
}

public class Restaurant {
    private String name;
    private List<MenuItem> menu;
    private List<Order> orders;
    private double totalSales;

    public Restaurant(String name) {
        this.name = name;
        this.menu = new ArrayList<>();
        this.orders = new ArrayList<>();
        this.totalSales = 0.0;
    }

    // Add item to menu
    public void addMenuItem(String itemName, double price) {
        menu.add(new MenuItem(itemName, price));
        System.out.println("Added " + itemName + " to the menu.");
    }

    // Display menu
    public void displayMenu() {
        System.out.println("\n---- Menu ----");
        for (int i = 0; i < menu.size(); i++) {
            MenuItem item = menu.get(i);
            System.out.println((i + 1) + ". " + item.name + " - $" + item.price);
        }
        System.out.println();
    }

    // Place an order
    public void placeOrder(int itemNumber, int quantity) {
        if (itemNumber < 1 || itemNumber > menu.size()) {
            System.out.println("Invalid item number.");
            return;
        }
        MenuItem item = menu.get(itemNumber - 1);
        Order order = new Order(item, quantity);
        orders.add(order);
        totalSales += order.getTotal();
        System.out.println("Ordered " + quantity + " x " + item.name);
    }

    // Display total sales
    public void displayTotalSales() {
        System.out.println("Total Sales: $" + totalSales);
    }

    // Main method
    public static void main(String[] args) {
        Restaurant restaurant = new Restaurant("My Java Restaurant");
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Restaurant Management ---");
            System.out.println("1. Add Menu Item");
            System.out.println("2. View Menu");
            System.out.println("3. Place Order");
            System.out.println("4. View Total Sales");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();  // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter item name: ");
                    String itemName = scanner.nextLine();
                    System.out.print("Enter item price: ");
                    double price = scanner.nextDouble();
                    restaurant.addMenuItem(itemName, price);
                    break;

                case 2:
                    restaurant.displayMenu();
                    break;

                case 3:
                    restaurant.displayMenu();
                    System.out.print("Enter item number: ");
                    int itemNumber = scanner.nextInt();
                    System.out.print("Enter quantity: ");
                    int quantity = scanner.nextInt();
                    restaurant.placeOrder(itemNumber, quantity);
                    break;

                case 4:
                    restaurant.displayTotalSales();
                    break;

                case 5:
                    System.out.println("Thank you for using the system!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
}