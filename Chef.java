package Assignment3;

/**
 * The Chef class represents a thread that waits for an order,
 * simulates cooking, then notifies the waiter.
 */
public class Chef extends Thread {
    private OrderItem currentOrder;

    /**
     * Called by Waiter to pass an order to the Chef.
     */
    public synchronized void prepare(OrderItem item) {
        this.currentOrder = item;
        notify(); // Wake up the chef thread to begin cooking
    }

    public void run() {
        while (true) {
            // Wait until an order is assigned
            synchronized (this) {
                while (currentOrder == null) {
                    try {
                        wait(); // Wait for an order to be assigned
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }

            try {
                System.out.println("Chef is preparing: " + currentOrder.getOrderItem());
                Thread.sleep(2000); // Simulate cooking time

                // Notify the waiter that the food is ready
                synchronized (currentOrder) {
                    currentOrder.notify();
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            // Reset current order so Chef is ready for the next one
            synchronized (this) {
                currentOrder = null;
            }
        }
    }
}
