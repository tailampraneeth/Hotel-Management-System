package hotel;

// WEEK 1: Inheritance + Method Overriding
public class StandardRoom extends Room {

    private boolean hasAC;

    // Constructor overloading
    public StandardRoom(int roomNumber) {
        super(roomNumber, RoomType.STANDARD);
        this.hasAC = false;
    }

    public StandardRoom(int roomNumber, boolean hasAC) {
        super(roomNumber, RoomType.STANDARD);
        this.hasAC = hasAC;
    }

    // WEEK 1: @Override  runtime polymorphism
    @Override
    public double calculateTariff() {
        return hasAC ? basePrice + 500 : basePrice;
    }

    @Override
    public String getRoomDescription() {
        return "Standard Room" + (hasAC ? " (AC)" : " (Non-AC)");
    }

    public boolean isHasAC() { return hasAC; }
}
