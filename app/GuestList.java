import java.util.ArrayList;

public class GuestList {
    private ArrayList<Guest> guests; // allows adding and removing guests/growing and shrinking

    public GuestList() {
        guests = new ArrayList<Guest>(); // creates empty guest list
    } // end GuestList()

    public boolean addGuest(Guest g) {
        if (findGuest(g.getName()) != null) { // no adding the same person twice
            return false;
        } // end if
        guests.add(g);
        return true;
    } // end addGuest(Guest g)

    public Guest findGuest(String name) { // takes in the name you're looking for
        for (int i = 0; i < guests.size(); i++) {
            Guest g = guests.get(i); // grabs the guest at spot i
            if (g.getName().equalsIgnoreCase(name)) { // ignoring case so "jane doe" still finds Jane Doe
                return g;
            } // end if
        } // end for
        return null; // nobody with that name
    } // end findGuest(String name)

    public boolean removeGuest(String name) {
        Guest g = findGuest(name);
        if (g == null) { // if there's no guest with this name, return false
            return false;
        } // end if
        guests.remove(g);
        return true;
    } // end removeGuest(String name)

    public int countAttending() {
        int total = 0;
        for (int i = 0; i < guests.size(); i++) {
            total += guests.get(i).getHeadcount(); // adds 2 for a plus one and 0 for people not coming
        } // end for
        return total;
    } // end countAttending()

    public void printMealCounts() {
        int chicken = 0;
        int pasta = 0;
        int veggie = 0;
        for (int i = 0; i < guests.size(); i++) {
            Guest g = guests.get(i); // grabs the guest at spot i
            if (g.getRsvp() == RSVPStatus.YES) { // only counting people who are coming
                if (g.getMeal().equals("chicken")) {
                    chicken += g.getHeadcount(); // a plus one gets the same meal
                } // end if
                else if (g.getMeal().equals("pasta")) {
                    pasta += g.getHeadcount();
                } // end else if
                else if (g.getMeal().equals("veggie")) {
                    veggie += g.getHeadcount();
                } // end else if
            } // end if
        } // end for
        System.out.println("Chicken: " + chicken);
        System.out.println("Pasta: " + pasta);
        System.out.println("Veggie: " + veggie);
        System.out.println("Total meals: " + (chicken + pasta + veggie));
    } // end printMealCounts()

    public void printPending() {
        for (int i = 0; i < guests.size(); i++) {
            if (guests.get(i).getRsvp() == RSVPStatus.PENDING) {
                System.out.println(guests.get(i));
            } // end if
        } // end for
    } // end printPending()

    public void printAll() {
        for (int i = 0; i < guests.size(); i++) {
            System.out.println(guests.get(i));
        } // end for
    } // end printAll()

    public ArrayList<Guest> getGuests() { // FileManager needs the list to save it
        return guests;
    } // end getGuests()

    public static void main(String[] args) {
        GuestList list = new GuestList();
        Guest a = new Guest("Jane Doe", false);
        Guest b = new Guest("John Smith", true);
        Guest c = new Guest("Amy Lee", false);
        list.addGuest(a);
        list.addGuest(b);
        list.addGuest(c);
        System.out.println("Duplicate added? " + list.addGuest(new Guest("jane doe", false))); // should be false

        a.setRsvp(RSVPStatus.YES);
        a.setMeal("chicken");
        b.setRsvp(RSVPStatus.YES);
        b.setMeal("pasta");
        c.setRsvp(RSVPStatus.NO);

        list.printAll();
        System.out.println("Attending: " + list.countAttending()); // checked by hand: jane 1 + john 2 = 3
        list.printMealCounts();
    } // end main(String[] args)
} // end GuestList
