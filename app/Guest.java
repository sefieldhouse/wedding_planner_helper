public class Guest implements Saveable {
    private String name;
    private RSVPStatus rsvp;
    private String meal;
    private boolean plusOne;
    private int tableNumber; // 0 means they're not seated yet

    public Guest(String name, boolean plusOne) {
        setName(name);
        this.plusOne = plusOne;
        rsvp = RSVPStatus.PENDING; // everyone starts as pending because nobody has answered yet
        meal = "none";
        tableNumber = 0;
    } // end Guest(String name, boolean plusOne)

    public void setName(String name) {
        if (name.isBlank()) {
            System.out.println("Name cannot be blank."); // prevents typos and false entries
        } // end if
        else {
            this.name = name;
        } // end else
    } // end setName(String name)

    public void setMeal(String meal) {
        if (meal.equals("chicken") || meal.equals("pasta") || meal.equals("veggie") || meal.equals("none")) { // only the menu options are allowed
            this.meal = meal;
        } // end if
        else {
            System.out.println("Invalid meal: " + meal); // keeps the old meal if it was a bad one
        } // end else
    } // end setMeal(String meal)

    public void setTableNumber(int tableNumber) {
        if (tableNumber < 0) { // can't have a negative table
            System.out.println("Table number cannot be negative.");
        } // end if
        else {
            this.tableNumber = tableNumber;
        } // end else
    } // end setTableNumber(int tableNumber)

    public void setRsvp(RSVPStatus rsvp) {
        this.rsvp = rsvp;
        if (rsvp == RSVPStatus.NO) { // if they said no they shouldn't keep a meal or a seat
            meal = "none";
            tableNumber = 0;
        } // end if
    } // end setRsvp(RSVPStatus rsvp)

    public String getName() {
        return name;
    } // end getName()

    public RSVPStatus getRsvp() {
        return rsvp;
    } // end getRsvp()

    public String getMeal() {
        return meal;
    } // end getMeal()

    public boolean getPlusOne() {
        return plusOne;
    } // end getPlusOne()

    public int getTableNumber() {
        return tableNumber;
    } // end getTableNumber()

    public int getHeadcount() { // how many people this guest actually brings
        if (rsvp != RSVPStatus.YES) { // not coming = nobody counts
            return 0;
        } // end if
        if (plusOne) {
            return 2; // plus one takes 2 seats and 2 meals
        } // end if
        return 1;
    } // end getHeadcount()

    public String toString() {
        String table = "Unseated";
        if (tableNumber != 0) {
            table = "Table " + tableNumber;
        } // end if
        String plus = "";
        if (plusOne) {
            plus = " (+1)";
        } // end if
        return name + plus + " | " + rsvp + " | " + meal + " | " + table; // looks like Jane Doe | YES | chicken | Table 3
    } // end toString()

    public String toFileString() {
        return name + "," + rsvp + "," + meal + "," + plusOne + "," + tableNumber; // name,rsvp,meal,plusOne,tableNumber
    } // end toFileString()

    public static Guest fromFileString(String line) {
        String[] parts = line.split(","); // chops the line up by the commas
        Guest g = new Guest(parts[0], Boolean.parseBoolean(parts[3])); // guest name is parts[0], parts[3] is plus one status (true or false) 
        g.setRsvp(RSVPStatus.valueOf(parts[1])); // rsvp has to go before meal since NO resets the meal
        g.setMeal(parts[2]); // like chicken. It goes through a setter so a bad meal gets rejected
        g.setTableNumber(Integer.parseInt(parts[4])); // this is for the table number
        return g;
    } // end fromFileString(String line)

    public static void main(String[] args) {
        Guest g = new Guest("Jane Doe", true);
        g.setRsvp(RSVPStatus.YES);
        g.setMeal("steak"); // should print an error
        g.setMeal("chicken");
        g.setTableNumber(3);
        System.out.println(g);
        System.out.println("Headcount: " + g.getHeadcount()); // should be 2 because of the plus one

        Guest copy = Guest.fromFileString(g.toFileString()); // save and load it back to make sure nothing changed
        System.out.println("Round trip: " + copy);

        g.setRsvp(RSVPStatus.NO); // meal and table should both reset
        System.out.println("After NO: " + g);
    } // end main(String[] args)
} // end Guest
