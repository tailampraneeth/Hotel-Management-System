package hotel;

import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;

// WEEK 5: FileWriter, FileReader  |  WEEK 6: Serialization, Deserialization
public class FileManager {

    private static final String BOOKINGS_FILE = "hotel_bookings.dat";
    private static final String LOG_FILE      = "hotel_log.txt";

    //  WEEK 6: Serialization 
    public static void saveBookings(ArrayList<Booking> bookings) {
        try (FileOutputStream fos = new FileOutputStream(BOOKINGS_FILE);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            oos.writeObject(bookings);
        } catch (IOException e) {
            System.err.println("Save error: " + e.getMessage());
        }
    }

    //  WEEK 6: Deserialization 
    @SuppressWarnings("unchecked")
    public static ArrayList<Booking> loadBookings() {
        File f = new File(BOOKINGS_FILE);
        if (!f.exists()) return new ArrayList<>();
        try (FileInputStream fis = new FileInputStream(BOOKINGS_FILE);
             ObjectInputStream ois = new ObjectInputStream(fis)) {
            return (ArrayList<Booking>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Load error: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    //  WEEK 5: FileWriter (append mode) 
    public static void logActivity(String message) {
        try (FileWriter fw = new FileWriter(LOG_FILE, true)) {   // append = true
            fw.write(LocalDateTime.now() + "  |  " + message + "\n");
        } catch (IOException e) {
            System.err.println("Log write error: " + e.getMessage());
        }
    }

    //  WEEK 5: FileReader 
    public static String readLog() {
        File f = new File(LOG_FILE);
        if (!f.exists()) return "(No log entries yet)";
        StringBuilder sb = new StringBuilder();
        try (FileReader fr = new FileReader(LOG_FILE)) {
            int ch;
            while ((ch = fr.read()) != -1) sb.append((char) ch);
        } catch (IOException e) {
            return "Error reading log: " + e.getMessage();
        }
        return sb.toString();
    }

    //  WEEK 5: FileOutputStream  binary export 
    public static void exportRoomReport(ArrayList<Room> rooms) {
        try (FileOutputStream fos = new FileOutputStream("room_report.txt")) {
            for (Room r : rooms) {
                String line = String.format("Room %d | %-15s | %.2f | %s%n",
                        r.getRoomNumber(), r.getRoomDescription(),
                        r.calculateTariff(), r.getAvailabilityStatus());
                fos.write(line.getBytes());
            }
        } catch (IOException e) {
            System.err.println("Export error: " + e.getMessage());
        }
    }
}
