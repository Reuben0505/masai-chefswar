import com.chefswar.models.*;
import com.chefswar.strategies.*;
import com.chefswar.utils.*;
import com.chefswar.interfaces.*;
import com.chefswar.services.*;
import com.chefswar.enums.*;
import java.util.*;

public class Main {
    private static List<Customer> customers = new ArrayList<>();
    private static List<Restaurant> restaurants = new ArrayList<>();

    public static void main(String[] args) {
        setupDemoRestaurants();
        mainMenu();
    }

    private static void setupDemoRestaurants() {
        Restaurant r1 = new Restaurant("FoodKing");
        Restaurant r2 = new Restaurant("SpiceHub");

        r1.registerObserver(r2);
        r2.registerObserver(r1);

        r1.addDish(new Dish("Burger", 100));
        r1.addDish(new Dish("Pizza", 200));
        r1.addDish(new Dish("Pasta", 150));
        r1.addDish(new Dish("Salad", 80));
        r1.addDish(new Dish("Sandwich", 90));

        r2.addDish(new Dish("Burger", 110));
        r2.addDish(new Dish("Pizza", 210));
        r2.addDish(new Dish("Pasta", 160));
        r2.addDish(new Dish("Salad", 85));
        r2.addDish(new Dish("Sandwich", 95));

        restaurants.add(r1);
        restaurants.add(r2);
    }

    private static void mainMenu() {
        while (true) {
            System.out.println("\n=== Chef's War ===");
            System.out.println("1. Register Customer");
            System.out.println("2. Browse Restaurants");
            System.out.println("3. Place Order");
            System.out.println("4. Drop Price (Simulate Price War)");
            System.out.println("5. View Customer Order History");
            System.out.println("6. Exit");

            int choice = ConsoleInput.readInt("Choose option: ");

            switch (choice) {
                case 1 -> registerCustomer();
                case 2 -> browseRestaurants();
                case 3 -> placeOrder();
                case 4 -> simulatePriceDrop();
                case 5 -> viewOrderHistory();
                case 6 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void registerCustomer() {
        String id = IdGenerator.generateCustomerId();
        String name = ConsoleInput.readString("Enter customer name: ");
        customers.add(new Customer(id, name));
        System.out.println("Customer registered with ID: " + id);
    }

    private static void browseRestaurants() {
        System.out.println("\n--- Restaurants ---");
        for (Restaurant r : restaurants) {
            System.out.println(r.getName() + (r.isBlocked() ? " [BLOCKED]" : ""));
            r.getMenu().values().forEach(d ->
                    System.out.println("  " + d.getName() + " - " + d.getPrice())
            );
        }
    }

    private static void placeOrder() {
        if (customers.isEmpty()) {
            System.out.println("No customers found. Register first.");
            return;
        }
        String custId = ConsoleInput.readString("Enter customer ID: ");
        Optional<Customer> custOpt = customers.stream().filter(c -> c.getId().equals(custId)).findFirst();
        if (custOpt.isEmpty()) {
            System.out.println("Customer not found.");
            return;
        }
        Customer customer = custOpt.get();

        browseRestaurants();
        String restName = ConsoleInput.readString("Enter restaurant name: ");
        Optional<Restaurant> restOpt = restaurants.stream().filter(r -> r.getName().equalsIgnoreCase(restName)).findFirst();
        if (restOpt.isEmpty()) {
            System.out.println("Restaurant not found.");
            return;
        }
        Restaurant restaurant = restOpt.get();
        if (restaurant.isBlocked()) {
            System.out.println("This restaurant is blocked.");
            return;
        }

        String dishName = ConsoleInput.readString("Enter dish name: ");
        Dish baseDish = restaurant.getMenu().get(dishName);
        if (baseDish == null) {
            System.out.println("Dish not found.");
            return;
        }

        boolean addCheese = ConsoleInput.readString("Add extra cheese? (y/n): ").equalsIgnoreCase("y");

        Customizable customizedDish = baseDish;
        if (addCheese) customizedDish = new ExtraCheese(customizedDish);

        double discountPercent = ConsoleInput.readDouble("Enter discount % (0 for none): ");
        DiscountStrategy discountStrategy = (discountPercent > 0)
                ? new PercentageDiscountStrategy(discountPercent)
                : new NoDiscountStrategy();

        Order order = new Order(List.of(new OrderItem(customizedDish)), discountStrategy);
        customer.addOrder(order);
        restaurant.addRevenue(order.calculateTotal());
        System.out.println("Order placed. Total bill (with GST): " + order.calculateTotal());
    }

    private static void simulatePriceDrop() {
        String restName = ConsoleInput.readString("Enter restaurant name: ");
        Optional<Restaurant> restOpt = restaurants.stream().filter(r -> r.getName().equalsIgnoreCase(restName)).findFirst();
        if (restOpt.isEmpty()) {
            System.out.println("Restaurant not found.");
            return;
        }
        Restaurant restaurant = restOpt.get();
        String dishName = ConsoleInput.readString("Enter dish name to drop price: ");
        double newPrice = ConsoleInput.readDouble("Enter new price: ");
        restaurant.updateDishPrice(dishName, newPrice);
        System.out.println("Price updated and notified competitors.");
    }

    private static void viewOrderHistory() {
        String custId = ConsoleInput.readString("Enter customer ID: ");
        Optional<Customer> custOpt = customers.stream().filter(c -> c.getId().equals(custId)).findFirst();
        if (custOpt.isEmpty()) {
            System.out.println("Customer not found.");
            return;
        }
        Customer customer = custOpt.get();
        System.out.println("\n--- Order History for " + customer.getName() + " ---");
        for (Order order : customer.getOrderHistory()) {
            order.getItems().forEach(item ->
                    System.out.println(item.getDescription() + " - " + item.getPrice()));
            System.out.println("Total: " + order.calculateTotal() + "\n");
        }
    }
}
