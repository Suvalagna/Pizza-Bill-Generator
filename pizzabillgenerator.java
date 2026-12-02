import java.util.*;

interface Discountable {
    double applyDiscount(double amount);
}

class Pizza implements Discountable {
    protected String size;
    protected double basePrice;
    protected List<String> toppings = new ArrayList<>();

    public Pizza(String size, double basePrice) {
        this.size = size;
        this.basePrice = basePrice;
    }

    public double getPrice() {
        return basePrice;
    }

    public double applyDiscount(double amount) {
        return amount * 0.95; // flat 5% discount
    }

    public void addTopping(String topping, double cost) {
        toppings.add(topping + " (Rs. " + cost + ")");
        basePrice += cost;
    }

    public String getDescription() {
        return size + " Pizza" + (toppings.isEmpty() ? "" : " + " + String.join(", ", toppings));
    }
}

class DeluxePizza extends Pizza {
    public DeluxePizza(String size, double basePrice) {
        super(size, basePrice);
    }

    public double getPrice() {
        return basePrice;
    }

    public double applyDiscount(double amount) {
        return amount * 0.90; // flat 10% discount
    }

    public String getDescription() {
        return size + " Deluxe Pizza" + (toppings.isEmpty() ? "" : " + " + String.join(", ", toppings));
    }
}

public class pizzabillgenerator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Predefined toppings menu
        Map<Integer, String> toppingNames = new HashMap<>();
        Map<Integer, Double> toppingPrices = new HashMap<>();
        toppingNames.put(1, "Cheese");
        toppingPrices.put(1, 50.0);
        toppingNames.put(2, "Olives");
        toppingPrices.put(2, 40.0);
        toppingNames.put(3, "Mushrooms");
        toppingPrices.put(3, 60.0);
        toppingNames.put(4, "Paneer");
        toppingPrices.put(4, 70.0);
        toppingNames.put(5, "Corn");
        toppingPrices.put(5, 30.0);

        System.out.println("===== Pizza Bill Generator =====");
        System.out.print("Enter pizza size (Small/Medium/Large): ");
        String size = sc.nextLine();

        double basePrice;
        switch (size.trim().toLowerCase()) {
            case "small":  basePrice = 150; break;
            case "medium": basePrice = 250; break;
            case "large":  basePrice = 350; break;
            default:       basePrice = 200; break;
        }

        System.out.print("Do you want a Deluxe Pizza? (yes/no): ");
        String deluxeChoice = sc.nextLine();

        Pizza pizza;
        if (deluxeChoice.trim().equalsIgnoreCase("yes")) {
            pizza = new DeluxePizza(size, basePrice);
        } else {
            pizza = new Pizza(size, basePrice);
        }

        // Show toppings menu
        System.out.println("\nAvailable Toppings:");
        for (int key : toppingNames.keySet()) {
            System.out.println(key + ". " + toppingNames.get(key) + " (Rs. " + toppingPrices.get(key) + ")");
        }

        // Let customer choose toppings
        while (true) {
            System.out.print("Choose a topping number (or 0 to finish): ");
            int choice = Integer.parseInt(sc.nextLine());
            if (choice == 0) break;
            if (toppingNames.containsKey(choice)) {
                pizza.addTopping(toppingNames.get(choice), toppingPrices.get(choice));
                System.out.println(toppingNames.get(choice) + " added!");
            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }

        double originalPrice = pizza.getPrice();
        double discountedPrice = pizza.applyDiscount(originalPrice);

        System.out.println("\n----- Your Bill -----");
        System.out.println("Item            : " + pizza.getDescription());
        System.out.printf("Original Price  : Rs. %.2f%n", originalPrice);
        System.out.printf("Discounted Price: Rs. %.2f%n", discountedPrice);
        System.out.println("----------------------");

        sc.close();
    }
}
