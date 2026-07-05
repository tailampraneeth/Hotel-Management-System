package hotel;

// WEEK 1: Inheritance + Interfaces
public class LuxuryRoom extends Room implements Amenities {

    private boolean hasJacuzzi;
    private boolean hasBalcony;

    public LuxuryRoom(int roomNumber) {
        super(roomNumber, RoomType.LUXURY);
        this.hasJacuzzi = true;
        this.hasBalcony = true;
    }

    @Override
    public double calculateTariff() {
        double tariff = basePrice;
        if (hasJacuzzi) tariff += 1000;
        if (hasBalcony) tariff += 500;
        return tariff;
    }

    @Override
    public String getRoomDescription() {
        return "Luxury Suite" +
               (hasJacuzzi ? " +Jacuzzi" : "") +
               (hasBalcony ? " +Balcony"  : "");
    }

    @Override public boolean provideWifi()      { return true; }
    @Override public boolean provideBreakfast() { return true; }

    @Override
    public String getAmenitiesDescription() {
        return "WiFi, Breakfast" +
               (hasJacuzzi ? ", Jacuzzi" : "") +
               (hasBalcony ? ", Balcony"  : "");
    }
}
