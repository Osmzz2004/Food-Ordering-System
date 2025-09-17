package Assignment3;


import javax.swing.JOptionPane;
import java.util.ArrayList;

/**
 * The Waiter class represents a thread responsible for:
 * - Picking up orders
 * - Passing them to the chef
 * - Waiting until food is ready
 * - Displaying a dialog once the full order is complete
 */
public class Waiter extends Thread {
    private final Restaurant restaurant;
    private final Chef chef;
    private final int orderNumber;
    private final boolean isEatIn;
    private final int tableNumber;
    private final ArrayList<OrderItem> servedItems = new ArrayList<>();

    public Waiter(Restaurant restaurant, Chef chef, int orderNumber, boolean isEatIn, int tableNumber) {
        this.restaurant = restaurant;
        this.chef = chef;
        this.orderNumber = orderNumber;
        this.isEatIn = isEatIn;
        this.tableNumber = tableNumber;
    }

    public void run() {
        try {
            // Continuously pick up and handle orders
            while (true) {
                OrderItem item = restaurant.pickUpOrder();
                if (item == null) break; // Exit if no more orders

                System.out.println("Waiter picked up: " + item.getOrderItem());

                // Synchronize on the order item to wait for the chef to finish
                synchronized (item) {
                    chef.prepare(item); // Give item to chef
                    item.wait();        // Wait until chef notifies
                }

                System.out.println("Waiter received prepared: " + item.getOrderItem());
                servedItems.add(item); // Track served items
            }

            // Simulate tray prep delay
            Thread.sleep(1500);

            // Build and show a message dialog once all items are served
            StringBuilder msg = new StringBuilder();
            msg.append("Order Number: #").append(orderNumber).append(" is ready!\n");
            if (isEatIn) {
                msg.append("Waiter has served it to Table ").append(tableNumber).append(".");
            } else {
                msg.append("This takeaway order is ready for pickup.");
            }

            JOptionPane.showMessageDialog(null, msg.toString(), "Order Ready", JOptionPane.INFORMATION_MESSAGE);
            System.out.println("Waiter: Order #" + orderNumber + " is served.");

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
