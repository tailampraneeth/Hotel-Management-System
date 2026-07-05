package hotel;

import java.io.Serializable;

// WEEK 1 : Abstract class  |  WEEK 6 : Serializable
public abstract class Room implements Serializable {

    private static final long serialVersionUID = 1L;

    // WEEK 1: Encapsulation  private members accessed via getters/setters
    protected int     roomNumber;
    protected RoomType roomType;
    protected double  basePrice;
    protected boolean isBooked;
    protected String  guestName;

    // WEEK 1: Constructor overloading
    public Room(int roomNumber, RoomType roomType) {
        this.roomNumber = roomNumber;
        this.roomType   = roomType;
        this.basePrice  = roomType.getPricePerNight();
        this.isBooked   = false;
        this.guestName  = "";
    }

    public Room(int roomNumber, RoomType roomType, double basePrice) {
        this(roomNumber, roomType);          // delegates to above
        this.basePrice = basePrice;
    }

    // WEEK 1: Abstract methods  must be overridden by subclasses
    public abstract double calculateTariff();
    public abstract String getRoomDescription();

    // WEEK 1: Concrete method in abstract class
    public void displayRoomDetails() {
        System.out.printf("Room %d [%s]  %.2f/night  (%s)%n",
                roomNumber, roomType, calculateTariff(), getAvailabilityStatus());
    }

    //  Getters & Setters (Encapsulation) 
    public int       getRoomNumber()      { return roomNumber; }
    public RoomType  getRoomType()        { return roomType;   }
    public double    getBasePrice()       { return basePrice;  }
    public void      setBasePrice(double p) { if (p > 0) basePrice = p; }
    public boolean   isBooked()           { return isBooked;  }
    public void      setBooked(boolean b) { isBooked = b;     }
    public String    getGuestName()       { return guestName; }
    public void      setGuestName(String n){ guestName = n;   }
    public String    getAvailabilityStatus(){ return isBooked ? "Occupied" : "Available"; }
}
