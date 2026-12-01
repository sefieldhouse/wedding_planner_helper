import java.util.ArrayList;

public class Budget {
    private double totalBudget;
    private ArrayList<Vendor> vendors;

    public Budget(double totalBudget) {
        setTotalBudget(totalBudget);
        vendors = new ArrayList<Vendor>();
    } // end Budget(double totalBudget)

    public void setTotalBudget(double totalBudget) {
        if (totalBudget <= 0) { // a budget of 0 or less doesn't make sense
            System.out.println("Budget must be more than zero.");
        } // end if
        else {
            this.totalBudget = totalBudget;
        } // end else
    } // end setTotalBudget(double totalBudget)

    public double getTotalBudget() {
        return totalBudget;
    } // end getTotalBudget()

    public ArrayList<Vendor> getVendors() {
        return vendors;
    } // end getVendors()

    public void addVendor(Vendor v) {
        vendors.add(v);
    } // end addVendor(Vendor v)

    public boolean removeVendor(String name) {
        for (int i = 0; i < vendors.size(); i++) {
            Vendor v = vendors.get(i); // grabs the vendor at spot i
            if (v.getName().equalsIgnoreCase(name)) {
                vendors.remove(v); // returning right away so the loop stops after removing
                return true;
            } // end if
        } // end for
        return false;
    } // end removeVendor(String name)

    public double getTotalCost(int guestCount) {
        double total = 0;
        for (int i = 0; i < vendors.size(); i++) {
            Vendor v = vendors.get(i); // grabs the vendor at spot i
            total += v.calculateCost(guestCount); // doesn't need to know what kind of vendor it is
        } // end for
        return total;
    } // end getTotalCost(int guestCount)

    public double getRemaining(int guestCount) {
        return totalBudget - getTotalCost(guestCount);
    } // end getRemaining(int guestCount)

    public void printReport(int guestCount) {
        System.out.println("--- Budget Report ---");
        for (int i = 0; i < vendors.size(); i++) {
            Vendor v = vendors.get(i); // grabs the vendor at spot i
            System.out.println(v.getType() + " - " + v.getName() + ": " + money(v.calculateCost(guestCount)));
        } // end for
        System.out.println("Total: " + money(getTotalCost(guestCount)) + " / Budget: " + money(totalBudget));

        double remaining = getRemaining(guestCount);
        if (remaining < 0) { // negative means over budget
            System.out.println("WARNING: You are " + money(-remaining) + " over budget."); // -remaining flips it so it doesn't say a negative number over budget
        } // end if
        else if (remaining < totalBudget * 0.10) { // within 10% of the budget
            System.out.println("Getting close to your budget!");
        } // end else if

        double foodTotal = 0;
        for (int i = 0; i < vendors.size(); i++) {
            Vendor v = vendors.get(i); // grabs the vendor at spot i
            if (v.countsTowardFoodMinimum()) { // just the caterer right now
                foodTotal += v.calculateCost(guestCount);
            } // end if
        } // end for
        for (int i = 0; i < vendors.size(); i++) {
            Vendor v = vendors.get(i); // grabs the vendor at spot i
            if (v instanceof Venue) { // only venues have a food minimum, asks "is this vendor actually a venue"
                Venue venue = (Venue) v; // treat v as a Venue so I can use getFoodDrinkMinimum(), which Vendor doesn't have
                if (foodTotal < venue.getFoodDrinkMinimum()) {
                    System.out.println("WARNING: Food and drink total is under the venue minimum of " + money(venue.getFoodDrinkMinimum()) + ".");
                } // end if
            } // end if
        } // end for
    } // end printReport(int guestCount)

    public static String money(double amount) {
        return String.format("$%,.2f", amount); // makes it look like $2,400.00
    } // end money(double amount)

    public static void main(String[] args) {
        Budget b = new Budget(9000);
        b.addVendor(new Venue("Aberdeen Manor", "555-3333", 3000, 3000));
        b.addVendor(new Caterer("Tasty Bites", "555-1111", 35));
        b.addVendor(new Photographer("505 Photography", "555-1234", 300, 8));
        b.addVendor(new DJ("DJ Mike", "555-2222", 1100, 0, 0));
        b.addVendor(new Florist("Petal Shop", "555-4444", 50, 12));
        b.printReport(68); // should print both warnings
    } // end main(String[] args)
} // end Budget
