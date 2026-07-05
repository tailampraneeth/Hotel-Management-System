package hotel;

import java.io.Serializable;

// WEEK 1: Encapsulation  |  WEEK 2: Wrapper classes & Autoboxing  |  WEEK 6: Serializable
public class Customer implements Serializable {

    private static final long serialVersionUID = 2L;

    // WEEK 2: Wrapper class objects instead of primitives
    private Integer customerId;
    private String  name;
    private String  contactNumber;
    private Integer allocatedRoomNumber;   // null when not checked-in
    private Integer daysStay;

    public Customer(int customerId, String name, String contactNumber) {
        this.customerId          = Integer.valueOf(customerId); // WEEK 2: Boxing
        this.name                = name;
        this.contactNumber       = contactNumber;
        this.allocatedRoomNumber = null;
        this.daysStay            = Integer.valueOf(0);          // Autoboxing
    }

    // WEEK 2: Unboxing when returning
    public int    getCustomerId()       { return customerId.intValue(); }
    public String getName()             { return name;                  }
    public void   setName(String n)     { this.name = n;               }
    public String getContactNumber()    { return contactNumber;         }
    public void   setContactNumber(String c) { contactNumber = c;      }

    public Integer getAllocatedRoomNumber()           { return allocatedRoomNumber; }
    public void    setAllocatedRoomNumber(Integer r)  { allocatedRoomNumber = r;   }

    public int  getDaysStay()             { return daysStay; }          // unboxing
    public void setDaysStay(int days)     { daysStay = days; }          // autoboxing

    public boolean isCheckedIn()          { return allocatedRoomNumber != null; }

    // WEEK 1: Method overloading
    public String getStatus()             { return isCheckedIn() ? "Checked-In (Room " + allocatedRoomNumber + ")" : "Not Booked"; }
    public String getStatus(boolean verbose) {
        if (!verbose) return getStatus();
        return isCheckedIn()
            ? String.format("Room %d for %d night(s)", allocatedRoomNumber, daysStay)
            : "Available for check-in";
    }
}
