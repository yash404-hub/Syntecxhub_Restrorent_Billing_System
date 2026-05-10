// Yash Kumar Gupta
import java.util.*;

class RestaurantBillingSystem {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<String> itemNames = new ArrayList<>();
    static ArrayList<Double> itemPrices = new ArrayList<>();

    static ArrayList<String> billItems = new ArrayList<>();
    static ArrayList<Integer> billQty = new ArrayList<>();
    static ArrayList<Double> billAmount = new ArrayList<>();

    public static void addDefaultItems() {
        itemNames.add("Burger");
        itemPrices.add(80.0);

        itemNames.add("Pizza");
        itemPrices.add(150.0);

        itemNames.add("Pasta");
        itemPrices.add(120.0);

        itemNames.add("Tea");
        itemPrices.add(20.0);
    }

    public static void showMenu() {
        System.out.println("\n===== Restaurant Menu =====");
        for (int i = 0; i < itemNames.size(); i++) {
            System.out.println((i + 1) + ". " + itemNames.get(i) + " - Rs. " + itemPrices.get(i));
        }
    }

    public static void addMenuItem() {
        System.out.print("Enter item name: ");
        String name = sc.nextLine();

        if (name.isEmpty()) {
            System.out.println("Item name cannot be empty.");
            return;
        }

        try {
            System.out.print("Enter item price: ");
            double price = Double.parseDouble(sc.nextLine());

            if (price <= 0) {
                System.out.println("Price must be greater than 0.");
            } else {
                itemNames.add(name);
                itemPrices.add(price);
                System.out.println("Menu item added successfully.");
            }
        } catch (Exception e) {
            System.out.println("Invalid price input.");
        }
    }

    public static void removeMenuItem() {
        showMenu();

        try {
            System.out.print("Enter item number to remove: ");
            int index = Integer.parseInt(sc.nextLine()) - 1;

            if (index >= 0 && index < itemNames.size()) {
                System.out.println(itemNames.get(index) + " removed from menu.");
                itemNames.remove(index);
                itemPrices.remove(index);
            } else {
                System.out.println("Invalid item number.");
            }
        } catch (Exception e) {
            System.out.println("Invalid input.");
        }
    }

    public static void orderItem() {
        showMenu();

        try {
            System.out.print("Enter item number: ");
            int index = Integer.parseInt(sc.nextLine()) - 1;

            if (index < 0 || index >= itemNames.size()) {
                System.out.println("Invalid item number.");
                return;
            }

            System.out.print("Enter quantity: ");
            int qty = Integer.parseInt(sc.nextLine());

            if (qty <= 0) {
                System.out.println("Quantity must be greater than 0.");
                return;
            }

            double amount = itemPrices.get(index) * qty;

            billItems.add(itemNames.get(index));
            billQty.add(qty);
            billAmount.add(amount);

            System.out.println("Item added to bill.");

        } catch (Exception e) {
            System.out.println("Invalid input.");
        }
    }

    public static void generateBill() {
        if (billItems.isEmpty()) {
            System.out.println("No items ordered yet.");
            return;
        }

        double subtotal = 0;

        System.out.println("\n========== RECEIPT ==========");
        System.out.println("Item\t\tQty\tAmount");

        for (int i = 0; i < billItems.size(); i++) {
            System.out.println(billItems.get(i) + "\t\t" + billQty.get(i) + "\tRs. " + billAmount.get(i));
            subtotal += billAmount.get(i);
        }

        double gst = subtotal * 0.05;
        double total = subtotal + gst;

        System.out.println("-----------------------------");
        System.out.println("Subtotal: Rs. " + subtotal);
        System.out.println("GST 5%: Rs. " + gst);
        System.out.println("Total Bill: Rs. " + total);
        System.out.println("=============================");
    }

    public static void main(String[] args) {

        addDefaultItems();

        int choice;

        do {
            System.out.println("\n===== Restaurant Billing System =====");
            System.out.println("1. Show Menu");
            System.out.println("2. Order Item");
            System.out.println("3. Add Menu Item");
            System.out.println("4. Remove Menu Item");
            System.out.println("5. Generate Bill");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        showMenu();
                        break;

                    case 2:
                        orderItem();
                        break;

                    case 3:
                        addMenuItem();
                        break;

                    case 4:
                        removeMenuItem();
                        break;

                    case 5:
                        generateBill();
                        break;

                    case 6:
                        System.out.println("Thank you! Program closed.");
                        break;

                    default:
                        System.out.println("Invalid choice! Enter 1 to 6.");
                }

            } catch (Exception e) {
                System.out.println("Please enter a valid number.");
                choice = 0;
            }

        } while (choice != 6);
    }
}