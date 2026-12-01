import java.util.ArrayList;

public class SeatingChart {
    private ArrayList<Table> tables;

    public SeatingChart() {
        tables = new ArrayList<Table>();
    } // end SeatingChart()

    public ArrayList<Table> getTables() {
        return tables;
    } // end getTables()

    public boolean addTable(int number, int capacity) {
        if (number < 1) {
            System.out.println("Table number must be at least 1.");
            return false;
        } // end if
        if (capacity < 1) {
            System.out.println("Capacity must be at least 1.");
            return false;
        } // end if
        if (findTable(number) != null) { // no duplicate table numbers
            System.out.println("Table " + number + " already exists.");
            return false;
        } // end if
        tables.add(new Table(number, capacity));
        return true;
    } // end addTable(int number, int capacity)

    public Table findTable(int number) {
        for (int i = 0; i < tables.size(); i++) {
            Table t = tables.get(i); // grabs the table at spot i
            if (t.getNumber() == number) { // checks if this table matches the one im looking for
                return t;
            } // end if
        } // end for
        return null; // no table with that number
    } // end findTable(int number)

    public void assignGuest(Guest g, int tableNum) {
        Table table = findTable(tableNum);
        if (table == null) {
            System.out.println("No table with that number.");
        } // end if
        else if (g.getRsvp() != RSVPStatus.YES) { // can't seat someone who isn't coming
            System.out.println("They have not RSVPed yes and cannot be seated.");
        } // end else if
        else if (!table.hasRoomFor(g)) { // doesn't let a table get overfilled
            System.out.println("That table is full.");
        } // end else if
        else {
            removeFromTable(g); // takes them off their old table first if they had one
            table.seat(g);
            g.setTableNumber(tableNum);
            System.out.println("Seated " + g.getName() + " at Table " + tableNum + " (" + table.seatsUsed() + "/" + table.getCapacity() + " seats filled).");
        } // end else
    } // end assignGuest(Guest g, int tableNum)

    public void removeFromTable(Guest g) {
        Table old = findTable(g.getTableNumber());
        if (old != null) {
            old.unseat(g);
        } // end if
        g.setTableNumber(0); // back to unseated
    } // end removeFromTable(Guest g)

    public void rebuild(GuestList list) { // puts everyone back at their tables after loading
        for (int i = 0; i < list.getGuests().size(); i++) {
            Guest g = list.getGuests().get(i); // grabs the guest at spot i
            Table t = findTable(g.getTableNumber());
            if (t != null) {
                t.seat(g);
            } // end if
        } // end for
    } // end rebuild(GuestList list)

    public void printChart() {
        for (int i = 0; i < tables.size(); i++) {
            Table t = tables.get(i); // grabs the table at spot i
            System.out.println(t);
        } // end for
    } // end printChart()

    public void printUnseated(GuestList list) {
        for (int i = 0; i < list.getGuests().size(); i++) {
            Guest g = list.getGuests().get(i); // grabs the guest at spot i
            if (g.getRsvp() == RSVPStatus.YES && g.getTableNumber() == 0) { // 2 checks at once, coming but no seat yet
                System.out.println(g);
            } // end if
        } // end for
    } // end printUnseated(GuestList list)

    public static void main(String[] args) {
        SeatingChart chart = new SeatingChart();
        chart.addTable(1, 2);
        chart.addTable(1, 8); // should say table 1 already exists

        Guest a = new Guest("Jane Doe", true);
        a.setRsvp(RSVPStatus.YES);
        Guest b = new Guest("John Smith", false);
        b.setRsvp(RSVPStatus.YES);
        Guest c = new Guest("Amy Lee", false);
        c.setRsvp(RSVPStatus.NO);

        chart.assignGuest(a, 1);
        chart.assignGuest(b, 1); // should say the table is full
        chart.assignGuest(c, 1); // should say she hasn't RSVPed yes
        chart.assignGuest(b, 5); // should say no table with that number
        chart.printChart();
    } // end main(String[] args)
} // end SeatingChart
