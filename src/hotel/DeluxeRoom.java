package hotel;

// WEEK 1: Multiple inheritance via interface  (extends Room + implements Amenities)
public class DeluxeRoom extends Room implements Amenities {

    private boolean wifiAvailable;
    private boolean breakfastIncluded;

    public DeluxeRoom(int roomNumber) {
        super(roomNumber, RoomType.DELUXE);
        this.wifiAvailable      = true;
        this.breakfastIncluded  = false;
    }

    public DeluxeRoom(int roomNumber, boolean wifi, boolean breakfast) {
        super(roomNumber, RoomType.DELUXE);
        this.wifiAvailable     = wifi;
        this.breakfastIncluded = breakfast;
    }

    @Override
    public double calculateTariff() {
        double tariff = basePrice;
        if (wifiAvailable)      tariff += 200;
        if (breakfastIncluded)  tariff += 500;
        return tariff;
    }

    @Override
    public String getRoomDescription() {
        return "Deluxe Room" +
               (wifiAvailable     ? " +WiFi"      : "") +
               (breakfastIncluded ? " +Breakfast"  : "");
    }

    //  Amenities interface implementation 
    @Override public boolean provideWifi()      { return wifiAvailable;     }
    @Override public boolean provideBreakfast() { return breakfastIncluded; }

    @Override
    public String getAmenitiesDescription() {
        StringBuilder sb = new StringBuilder();
        if (wifiAvailable)     sb.append("WiFi ");
        if (breakfastIncluded) sb.append("Breakfast");
        return sb.toString().trim().isEmpty() ? "None" : sb.toString().trim();
    }
}
