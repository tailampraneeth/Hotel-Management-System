package hotel;

import java.io.Serializable;
import java.time.LocalDate;

// WEEK 6: Serialization / Deserialization
public class Booking implements Serializable {

    private static final long serialVersionUID = 3L;

    private int    bookingId;
    private int    customerId;
    private int    roomNumber;
    private String guestName;
    private int    daysStay;
    private double totalAmount;
    private String bookingDate;
    private String roomDescription;

    public Booking(int bookingId, int customerId, int roomNumber,
                   String guestName, int daysStay,
                   double totalAmount, String roomDescription) {
        this.bookingId       = bookingId;
        this.customerId      = customerId;
        this.roomNumber      = roomNumber;
        this.guestName       = guestName;
        this.daysStay        = daysStay;
        this.totalAmount     = totalAmount;
        this.roomDescription = roomDescription;
        this.bookingDate     = LocalDate.now().toString();
    }

    public int    getBookingId()       { return bookingId;       }
    public int    getCustomerId()      { return customerId;      }
    public int    getRoomNumber()      { return roomNumber;      }
    public String getGuestName()       { return guestName;       }
    public int    getDaysStay()        { return daysStay;        }
    public double getTotalAmount()     { return totalAmount;     }
    public String getBookingDate()     { return bookingDate;     }
    public String getRoomDescription() { return roomDescription; }

    @Override
    public String toString() {
        return String.format("Booking #%d | %s | Room %d | %d night(s) | %.2f",
                bookingId, guestName, roomNumber, daysStay, totalAmount);
    }
}
