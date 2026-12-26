import javax.swing.*;
import java.util.*;

class Order {
    int token;
    String name, items;
    double total;

    Order(int token, String name, String items, double total) {
        this.token = token;
        this.name = name;
        this.items = items;
        this.total = total;
    }
}

public class SmartCanteenGUI {

    static Queue<Order> queue = new LinkedList<>();
    static int token = 1;

    static String[] food = {
        "Idli", "Dosa", "Fried Rice",
        "Biryani", "Tea", "Coffee"
    };

    static double[] price = {
        30, 40, 70, 100, 15, 20
    };

    // Display Menu
    static void menu() {
        String s = "========== CANTEEN MENU ==========\n";

        for (int i = 0; i < food.length; i++)
            s += (i + 1) + ". " + food[i]
                    + " - Rs." + price[i] + "\n";

        JOptionPane.showMessageDialog(null, s);
    }

    // Place Order
    static void placeOrder() {

        String name = JOptionPane.showInputDialog(
                "Enter Customer Name:");

        if (name == null || name.isEmpty())
            return;

        String items = "";
        double total = 0;

        while (true) {

            String choice = JOptionPane.showInputDialog(
                    "Enter Food Number (1-6)\n"
                    + "Enter 0 to Finish");

            if (choice == null || choice.equals("0"))
                break;

            int c;

            try {
                c = Integer.parseInt(choice);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                        null, "Invalid choice!");
                continue;
            }

            if (c < 1 || c > 6) {
                JOptionPane.showMessageDialog(
                        null, "Invalid food choice!");
                continue;
            }

            int qty;

            try {
                qty = Integer.parseInt(
                        JOptionPane.showInputDialog(
                                "Enter Quantity:"));
            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                        null, "Invalid quantity!");
                continue;
            }

            if (qty <= 0) {
                JOptionPane.showMessageDialog(
                        null, "Quantity must be greater than 0!");
                continue;
            }

            double amount = price[c - 1] * qty;

            items += food[c - 1] + " x " + qty
                    + " = Rs." + amount + "\n";

            total += amount;
        }

        if (items.isEmpty()) {
            JOptionPane.showMessageDialog(
                    null, "No items ordered.");
            return;
        }

        Order o = new Order(
                token, name, items, total);

        queue.add(o);

        JOptionPane.showMessageDialog(
                null,
                "===== ORDER PLACED =====\n\n"
                + "Token : " + token + "\n"
                + "Customer : " + name + "\n\n"
                + items
                + "\nTotal : Rs." + total
        );

        token++;
    }

    // Serve Customer
    static void serve() {

        if (queue.isEmpty()) {
            JOptionPane.showMessageDialog(
                    null, "No pending orders.");
            return;
        }

        Order o = queue.poll();

        JOptionPane.showMessageDialog(
                null,
                "===== SERVING ORDER =====\n\n"
                + "Token : " + o.token + "\n"
                + "Customer : " + o.name + "\n\n"
                + o.items
                + "\nTotal : Rs." + o.total
                + "\n\nOrder served successfully!"
        );
    }

    // Display Pending Orders
    static void pending() {

        if (queue.isEmpty()) {
            JOptionPane.showMessageDialog(
                    null, "No pending orders.");
            return;
        }

        String s = "===== PENDING ORDERS =====\n\n";

        for (Order o : queue) {

            s += "Token : " + o.token + "\n";
            s += "Customer : " + o.name + "\n";
            s += o.items;
            s += "Total : Rs." + o.total;
            s += "\n--------------------------\n";
        }

        JOptionPane.showMessageDialog(null, s);
    }

    // Search Order
    static void search() {

        if (queue.isEmpty()) {
            JOptionPane.showMessageDialog(
                    null, "No pending orders.");
            return;
        }

        int t;

        try {
            t = Integer.parseInt(
                    JOptionPane.showInputDialog(
                            "Enter Token Number:"));
        } catch (Exception e) {
            return;
        }

        for (Order o : queue) {

            if (o.token == t) {

                JOptionPane.showMessageDialog(
                        null,
                        "===== ORDER FOUND =====\n\n"
                        + "Token : " + o.token + "\n"
                        + "Customer : " + o.name + "\n\n"
                        + o.items
                        + "Total : Rs." + o.total
                );

                return;
            }
        }

        JOptionPane.showMessageDialog(
                null, "Order not found.");
    }

    // Main GUI
    public static void main(String[] args) {

        while (true) {

            String[] options = {
                "Display Menu",
                "Place Order",
                "Serve Customer",
                "Pending Orders",
                "Search Order",
                "Exit"
            };

            int choice = JOptionPane.showOptionDialog(
                    null,
                    "SMART CANTEEN QUEUE SYSTEM",
                    "Canteen Management",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    options,
                    options[0]
            );

            switch (choice) {

                case 0:
                    menu();
                    break;

                case 1:
                    placeOrder();
                    break;

                case 2:
                    serve();
                    break;

                case 3:
                    pending();
                    break;

                case 4:
                    search();
                    break;

                case 5:
                case -1:
                    JOptionPane.showMessageDialog(
                            null,
                            "Thank you for using Smart Canteen!");
                    System.exit(0);
            }
        }
    }
}