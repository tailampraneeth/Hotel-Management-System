package hotel;

import java.util.function.Consumer;

// WEEK 3: Multithreading  |  WEEK 4: Synchronization, wait(), notify()
public class BookingService {

    private final HotelDataStore store;

    // WEEK 4: Shared state guarded by synchronization
    private int pendingRequests = 0;

    public BookingService(HotelDataStore store) { this.store = store; }

    //  WEEK 4: synchronized method 
    public synchronized Booking processBooking(Customer customer, Room room, int days) {
        if (room.isBooked()) return null;
        try {
            Thread.sleep(80); // WEEK 3: sleep()  simulate processing delay
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        Booking b = store.bookRoom(customer, room, days);
        FileManager.logActivity("BOOKED  Room " + room.getRoomNumber() +
                " for " + customer.getName() + " (" + days + " nights)");
        notifyAll(); // WEEK 4: notify waiting threads
        return b;
    }

    // WEEK 4: synchronized checkout
    public synchronized boolean processCheckout(int roomNumber) {
        boolean result = store.checkoutRoom(roomNumber);
        if (result) FileManager.logActivity("CHECKOUT Room " + roomNumber);
        return result;
    }

    //  WEEK 3: Thread via Runnable interface 
    public static Thread createServiceThread(String serviceName, Consumer<String> onDone) {
        Runnable task = () -> {                         // Runnable (lambda)
            System.out.println("[Thread] " + serviceName + " started.");
            try {
                Thread.sleep(300);                      // WEEK 3: sleep()
                Thread.yield();                         // WEEK 3: yield()
                onDone.accept(serviceName + " completed.");
            } catch (InterruptedException e) {
                System.out.println("[Thread] " + serviceName + " interrupted.");
                Thread.currentThread().interrupt();
            }
        };
        Thread t = new Thread(task, serviceName);
        return t;
    }

    // WEEK 3: Thread via Thread class extension 
    public static class HousekeepingThread extends Thread {
        private final String roomLabel;
        private final Consumer<String> logger;

        public HousekeepingThread(String roomLabel, Consumer<String> logger) {
            super("Housekeeping-" + roomLabel);
            this.roomLabel = roomLabel;
            this.logger    = logger;
        }

        @Override
        public void run() {
            for (int step = 1; step <= 3; step++) {
                String msg = roomLabel + "  cleaning step " + step + "/3";
                System.out.println("[" + getName() + "] " + msg);
                logger.accept(msg);
                try { Thread.sleep(200); } catch (InterruptedException e) { break; }
            }
            logger.accept(roomLabel + " housekeeping complete.");
        }
    }

    // WEEK 4: Producer-Consumer pattern (wait / notify) 
    static class RequestBuffer {
        private String  request   = null;
        private boolean available = false;

        synchronized void produce(String req) {
            while (available) {
                try { wait(); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            }
            request   = req;
            available = true;
            System.out.println("[Producer] Queued: " + req);
            notify();
        }

        synchronized String consume() {
            while (!available) {
                try { wait(); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            }
            available = false;
            System.out.println("[Consumer] Processing: " + request);
            notify();
            return request;
        }
    }
}
