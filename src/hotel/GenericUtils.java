package hotel;

// WEEK 7: Generic methods and bounded types
public class GenericUtils {

    // WEEK 7: Generic method  works with any type T
    public static <T> String formatInfo(String label, T value) {
        return label + ": " + value;
    }

    // WEEK 7: Bounded generic method  T must extend Number
    public static <T extends Number> double computeTotal(T pricePerNight, T nights) {
        return pricePerNight.doubleValue() * nights.doubleValue();
    }

    // WEEK 7: Generic array display
    public static <T> String arrayToString(T[] array) {
        if (array == null || array.length == 0) return "[]";
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < array.length; i++) {
            sb.append(array[i]);
            if (i < array.length - 1) sb.append(", ");
        }
        return sb.append("]").toString();
    }

    // Generic method to print room info pairs
    public static <T, U> void printPair(Pair<T, U> pair) {
        System.out.println("  " + pair.getFirst() + "  " + pair.getSecond());
    }
}
