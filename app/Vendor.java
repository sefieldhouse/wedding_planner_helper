import java.util.ArrayList;

public abstract class Vendor implements Saveable { // parent class for all 5 vendor types
    private String name;
    private String phone; // string because we aren't doing math on it
    private double deposit;

    public Vendor(String name, String phone) {
        this.name = name;
        this.phone = phone;
        deposit = 0; // no deposit until one gets set
    } // end Vendor(String name, String phone)

    public void setDeposit(double deposit) {
        if (deposit < 0) {
            System.out.println("Deposit cannot be negative.");
        } // end if
        else {
            this.deposit = deposit;
        } // end else
    } // end setDeposit(double deposit)

    public String getName() {
        return name;
    } // end getName()

    public String getPhone() {
        return phone;
    } // end getPhone()

    public double getDeposit() {
        return deposit;
    } // end getDeposit()

    public abstract double calculateCost(int guestCount); // each vendor figures out its own cost

    public abstract String getType(); // returns "caterer", "dj", etc.

    public boolean countsTowardFoodMinimum() {
        return false; // only the caterer counts toward the food minimum
    } // end countsTowardFoodMinimum()

    public String toString() {
        return getType() + ": " + name + " (" + phone + ")";
    } // end toString()

    public static Vendor fromFileString(String line) {
        String[] parts = line.split(",");
        if (parts[0].equals("caterer")) { // first word tells me which subclass to build
            return new Caterer(parts[1], parts[2], Double.parseDouble(parts[3]));
        } // end if
        else if (parts[0].equals("photographer")) {
            return new Photographer(parts[1], parts[2], Double.parseDouble(parts[3]), Integer.parseInt(parts[4]));
        } // end else if
        else if (parts[0].equals("dj")) {
            return new DJ(parts[1], parts[2], Double.parseDouble(parts[3]), Double.parseDouble(parts[4]), Integer.parseInt(parts[5]));
        } // end else if
        else if (parts[0].equals("venue")) {
            return new Venue(parts[1], parts[2], Double.parseDouble(parts[3]), Double.parseDouble(parts[4]));
        } // end else if
        else if (parts[0].equals("florist")) {
            return new Florist(parts[1], parts[2], Double.parseDouble(parts[3]), Integer.parseInt(parts[4]));
        } // end else if
        else {
            System.out.println("Unknown vendor type"); // shouldn't happen unless the file got edited
            return null;
        } // end else
    } // end fromFileString(String line)

    public static void main(String[] args) {
        ArrayList<Vendor> vendors = new ArrayList<Vendor>(); // one list can hold every vendor type
        vendors.add(new Caterer("Tasty Bites", "555-1111", 35));
        vendors.add(new Photographer("505 Photography", "555-1234", 300, 8));
        vendors.add(new DJ("DJ Mike", "555-2222", 900, 100, 2));
        vendors.add(new Venue("Aberdeen Manor", "555-3333", 3000, 3000));
        vendors.add(new Florist("Petal Shop", "555-4444", 50, 12));

        for (int i = 0; i < vendors.size(); i++) {
            Vendor v = vendors.get(i); // grabs the vendor at spot i
            System.out.println(v + " costs $" + v.calculateCost(50)); // each one should use its own formula
            System.out.println("  Round trip: " + Vendor.fromFileString(v.toFileString()));
        } // end for
    } // end main(String[] args)
} // end Vendor
