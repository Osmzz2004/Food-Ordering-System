package Assignment3;

import java.util.LinkedList;
import java.util.Queue;

/**
 * The Restaurant class acts as a shared order queue between Waiter and Chef.
 * Waiters place orders into the queue, and chefs pick them up for preparation.
 */
public class Restaurant {
    private final Queue<OrderItem> orders = new LinkedList<>(); // Queue to hold pending orders
    private boolean ordersDone = false; // Flag to indicate if all orders have been placed

    /**
     * Called by a Waiter to place an order into the queue.
     */
    public synchronized void placeOrder(OrderItem order) {
        orders.add(order); // Add order to queue
        System.out.println("Order placed: " + order.getOrderItem());
        notifyAll(); // Notify any threads waiting for new orders
    }

    /**
     * Called by a Waiter to pick up an order.
     * Waits if the queue is empty and orders aren't marked as done.
     */
    public synchronized OrderItem pickUpOrder() throws InterruptedException {
        while (orders.isEmpty() && !ordersDone) {
            wait(); // Wait until there's an order or all orders are done
        }
        return orders.poll(); // Returns the next order, or null if empty and done
    }

    /**
     * Marks that no more orders will be placed.
     * Notifies all waiting threads so they can shut down.
     */
    public synchronized void setOrdersDone() {
        ordersDone = true;
        notifyAll(); // Wake up threads waiting on pickUpOrder()
    }

    /**
     * Checks whether all orders have been processed.
     */
    public synchronized boolean allOrdersProcessed() {
        return ordersDone && orders.isEmpty();
    }
}

