import java.util.ArrayList;

public class Table implements Saveable {
    private int number;
    private int capacity;
    private ArrayList<Guest> seated; // same Guest objects as the GuestList, not copies

    public Table(int number, int capacity) {
        this.number = number;
        this.capacity = capacity;
        seated = new ArrayList<Guest>();
    } // end Table(int number, int capacity)

    public int getNumber() {
        return number;
    } // end getNumber()

    public int getCapacity() {
        return capacity;
    } // end getCapacity()

    public int seatsUsed() {
        int used = 0;
        for (int i = 0; i < seated.size(); i++) {
            Guest g = seated.get(i); // grabs the guest at spot i
            used += g.getHeadcount(); // a plus one takes 2 seats
        } // end for
        return used;
    } // end seatsUsed()

    public boolean hasRoomFor(Guest g) {
        return seatsUsed() + g.getHeadcount() <= capacity; // true if they fit
    } // end hasRoomFor(Guest g)

    public void seat(Guest g) {
        seated.add(g);
    } // end seat(Guest g)

    public void unseat(Guest g) {
        seated.remove(g);
    } // end unseat(Guest g)

    public String toString() {
        String names = "";
        for (int i = 0; i < seated.size(); i++) {
            if (i > 0) { // comma before every name except the first
                names += ", ";
            } // end if
            names += seated.get(i).getName();
        } // end for
        return "Table " + number + " (" + seatsUsed() + "/" + capacity + "): " + names;
    } // end toString()

    public String toFileString() {
        return number + "," + capacity; // guests remember their own table so I don't save them here
    } // end toFileString()

    public static void main(String[] args) {
        Table t = new Table(1, 2);
        Guest a = new Guest("Jane Doe", true); // she has a +1 and takes up 2 seats
        a.setRsvp(RSVPStatus.YES);
        Guest b = new Guest("John Smith", false); // no room for poor johnny :(
        b.setRsvp(RSVPStatus.YES);

        t.seat(a); // seats Jane and her +1
        System.out.println(t);
        System.out.println("Room for John? " + t.hasRoomFor(b)); // should be false, the plus one filled it
    } // end main(String[] args)
} // end Table
