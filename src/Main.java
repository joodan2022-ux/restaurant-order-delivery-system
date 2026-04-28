import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        SinglyLinkedList<MenuItem> menu = new SinglyLinkedList<>();
        LLQueue<Order> orders = new LLQueue<>();
        LLQueue<Delivery> deliveries = new LLQueue<>();

        menu.addMenuItem(new MenuItem("Burger", 15.0, "Food"));
        menu.addMenuItem(new MenuItem("Pizza", 25.0, "Food"));
        menu.addMenuItem(new MenuItem("Cola", 5.0, "Drink"));
        menu.addMenuItem(new MenuItem("Water", 2.0, "Drink"));

        int choice = 0;

        while (choice != 11) {
            printMenu();

            try {
                System.out.print("Enter choice: ");
                choice = input.nextInt();
                input.nextLine();

                switch (choice) {
                    case 1:
                        menu.displayMenu();
                        break;

                    case 2:
                        System.out.print("Enter item name: ");
                        String name = input.nextLine();

                        System.out.print("Enter price: ");
                        double price = input.nextDouble();
                        input.nextLine();

                        System.out.print("Enter category: ");
                        String category = input.nextLine();

                        menu.addMenuItem(new MenuItem(name, price, category));
                        System.out.println("Item added successfully!");
                        break;

                    case 3:
                        System.out.print("Enter item name to remove: ");
                        String removeName = input.nextLine();

                        if (menu.removeItem(removeName)) {
                            System.out.println("Item removed successfully!");
                        } else {
                            System.out.println("Item not found.");
                        }
                        break;

                    case 4:
                        System.out.print("Enter name to search: ");
                        String searchName = input.nextLine();

                        MenuItem found = menu.searchItem(searchName);

                        if (found != null) {
                            System.out.println(found);
                        } else {
                            System.out.println("Item not found.");
                        }
                        break;

                    case 5:
                        System.out.print("Enter customer name: ");
                        String customerName = input.nextLine();

                        System.out.print("Enter item name: ");
                        String itemName = input.nextLine();

                        MenuItem item = menu.searchItem(itemName);

                        if (item != null) {
                            int orderID = (int) (Math.random() * 900) + 100;
                            orders.addOrder(new Order(orderID, customerName, item));
                            System.out.println("Order placed successfully!");
                        } else {
                            System.out.println("Item is not available.");
                        }
                        break;

                    case 6:
                        Order nextOrder = orders.prepareOrder();

                        if (nextOrder == null) {
                            System.out.println("No pending orders.");
                        } else {
                            nextOrder.setStatus("Preparing");
                            System.out.println("Prepared: " + nextOrder);

                            Delivery delivery = new Delivery(1, "Delivery driver", nextOrder, "Out for Delivery");
                            deliveries.enqueue(delivery);
                        }
                        break;

                    case 7:
                        deliveries.trackDelivery();
                        break;

                    case 8:
                        System.out.println("Average Menu Price: " + menu.getAveragePrice() + " SAR");
                        break;

                    case 9:
                        MenuItem cheapest = menu.getCheapestItem();

                        if (cheapest != null) {
                            System.out.println("Cheapest Menu Item: " + cheapest);
                        } else {
                            System.out.println("Menu is empty.");
                        }
                        break;

                    case 10:
                        System.out.println("Total Pending Orders Amount: " + orders.getTotalOrdersAmount() + " SAR");
                        break;

                    case 11:
                        System.out.println("Exiting system...");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Please try again.");
                input.nextLine();
            }
        }

        input.close();
    }

    public static void printMenu() {
        System.out.println("\n=== Restaurant Ordering & Delivery System ===");
        System.out.println("1. Display Menu");
        System.out.println("2. Add Menu Item");
        System.out.println("3. Remove Menu Item");
        System.out.println("4. Search Menu Item");
        System.out.println("5. Place Order");
        System.out.println("6. Prepare Next Order");
        System.out.println("7. Track Deliveries");
        System.out.println("8. Show Average Menu Price");
        System.out.println("9. Show Cheapest Menu Item");
        System.out.println("10. Show Total Orders Amount");
        System.out.println("11. Exit");
    }
}
