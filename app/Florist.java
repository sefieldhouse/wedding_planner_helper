public class Florist extends Vendor {
    private double pricePerArrangement;
    private int arrangements;

    public Florist(String name, String phone, double pricePerArrangement, int arrangements) {
        super(name, phone); // Vendor handles the name and phone
        setPricePerArrangement(pricePerArrangement);
        setArrangements(arrangements);
    } // end Florist(String name, String phone, double pricePerArrangement, int arrangements)

    public void setPricePerArrangement(double pricePerArrangement) {
        if (pricePerArrangement < 0) {
            System.out.println("Price per arrangement cannot be negative.");
        } // end if
        else {
            this.pricePerArrangement = pricePerArrangement;
        } // end else
    } // end setPricePerArrangement(double pricePerArrangement)

    public void setArrangements(int arrangements) {
        if (arrangements < 0) {
            System.out.println("Arrangements cannot be negative.");
        } // end if
        else {
            this.arrangements = arrangements;
        } // end else
    } // end setArrangements(int arrangements)

    public double getPricePerArrangement() {
        return pricePerArrangement;
    } // end getPricePerArrangement()

    public int getArrangements() {
        return arrangements;
    } // end getArrangements()

    public double calculateCost(int guestCount) {
        return pricePerArrangement * arrangements; // ignores guestCount
    } // end calculateCost(int guestCount)

    public String getType() {
        return "florist";
    } // end getType()

    public String toFileString() {
        return getType() + "," + getName() + "," + getPhone() + "," + pricePerArrangement + "," + arrangements;
    } // end toFileString()
} // end Florist
