package hotel;

// WEEK 2: Enumeration with constructor and methods
public enum RoomType {

    STANDARD("Standard", 2000.0),
    DELUXE("Deluxe",    3500.0),
    LUXURY("Luxury",    5500.0);

    private final String displayName;
    private final double pricePerNight;

    // Enum constructor
    RoomType(String displayName, double pricePerNight) {
        this.displayName    = displayName;
        this.pricePerNight  = pricePerNight;
    }

    // Enum methods
    public String  getDisplayName()           { return displayName; }
    public double  getPricePerNight()         { return pricePerNight; }

    // Bounded-type-like calculation (mirrors Week 7 concept)
    public double calculateCost(int nights)   { return pricePerNight * nights; }

    @Override
    public String toString()                  { return displayName; }
}
