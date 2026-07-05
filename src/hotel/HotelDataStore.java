package hotel;

import java.util.*;

// WEEK 8: Collection Framework  ArrayList, HashMap, Iterator, Collections.sort()
public class HotelDataStore {

    // WEEK 8: ArrayList for rooms, customers, bookings
    private final ArrayList<Room>     rooms     = new ArrayList<>();
    private final ArrayList<Customer> customers = new ArrayList<>();
    private final ArrayList<Booking>  bookings  = new ArrayList<>();

    // WEEK 8: HashMap  room number  customer (for O(1) lookup)
    private final HashMap<Integer, Customer> roomGuestMap = new HashMap<>();

    private int customerIdCounter = 1000;
    private int bookingIdCounter  = 5000;

    // Singleton
    private static HotelDataStore instance;

    private HotelDataStore() {
        initDefaultRooms();
    }

    public static synchronized HotelDataStore getInstance() {
        if (instance == null) instance = new HotelDataStore();
        return instance;
    }

    //  Seed data 
    private void initDefaultRooms() {
        rooms.add(new StandardRoom(101, false));
        rooms.add(new StandardRoom(102, true));
        rooms.add(new StandardRoom(103, true));
        rooms.add(new DeluxeRoom(201, true, false));
        rooms.add(new DeluxeRoom(202, true, true));
        rooms.add(new DeluxeRoom(203, false, true));
        rooms.add(new LuxuryRoom(301));
        rooms.add(new LuxuryRoom(302));
    }

    //  Room Operations 
    public void addRoom(Room room) { rooms.add(room); }

    public ArrayList<Room> getAllRooms() { return rooms; }

    // WEEK 8: Iterator usage
    public ArrayList<Room> getAvailableRooms() {
        ArrayList<Room> available = new ArrayList<>();
        Iterator<Room> it = rooms.iterator();
        while (it.hasNext()) {
            Room r = it.next();
            if (!r.isBooked()) available.add(r);
        }
        return available;
    }

    public Room getRoomByNumber(int num) {
        for (Room r : rooms) if (r.getRoomNumber() == num) return r;
        return null;
    }

    // WEEK 8: Collections.sort()  by tariff
    public ArrayList<Room> getRoomsSortedByPrice() {
        ArrayList<Room> sorted = new ArrayList<>(rooms);
        Collections.sort(sorted, Comparator.comparingDouble(Room::calculateTariff));
        return sorted;
    }

    //  Customer Operations 
    public Customer addCustomer(String name, String contact) {
        Customer c = new Customer(++customerIdCounter, name, contact);
        customers.add(c);
        return c;
    }

    public ArrayList<Customer> getAllCustomers()    { return customers; }

    public Customer getCustomerById(int id) {
        for (Customer c : customers) if (c.getCustomerId() == id) return c;
        return null;
    }

    //  Booking & Checkout 
    public Booking bookRoom(Customer customer, Room room, int days) {
        double total = room.calculateTariff() * days;
        Booking b = new Booking(
            ++bookingIdCounter,
            customer.getCustomerId(),
            room.getRoomNumber(),
            customer.getName(),
            days, total,
            room.getRoomDescription()
        );
        bookings.add(b);
        room.setBooked(true);
        room.setGuestName(customer.getName());
        customer.setAllocatedRoomNumber(room.getRoomNumber());  // autoboxing
        customer.setDaysStay(days);
        roomGuestMap.put(room.getRoomNumber(), customer);        // HashMap put
        return b;
    }

    public boolean checkoutRoom(int roomNumber) {
        Room r = getRoomByNumber(roomNumber);
        if (r == null || !r.isBooked()) return false;
        Customer c = roomGuestMap.get(roomNumber);               // HashMap get
        if (c != null) {
            c.setAllocatedRoomNumber(null);
            c.setDaysStay(0);
            roomGuestMap.remove(roomNumber);
        }
        r.setBooked(false);
        r.setGuestName("");
        return true;
    }

    public ArrayList<Booking>            getAllBookings()     { return bookings;     }
    public HashMap<Integer, Customer>    getRoomGuestMap()   { return roomGuestMap; }

    // Stats helpers
    public long countAvailable() { return rooms.stream().filter(r -> !r.isBooked()).count(); }
    public long countOccupied()  { return rooms.stream().filter(Room::isBooked).count();     }
}
