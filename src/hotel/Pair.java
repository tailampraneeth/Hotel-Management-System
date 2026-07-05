package hotel;

// WEEK 7: Generic class with two type parameters
public class Pair<T, U> {

    private T first;
    private U second;

    public Pair(T first, U second) {
        this.first  = first;
        this.second = second;
    }

    public T getFirst()  { return first;  }
    public U getSecond() { return second; }

    public void display() {
        System.out.println("(" + first + "    " + second + ")");
    }

    @Override
    public String toString() {
        return "(" + first + ", " + second + ")";
    }
}
