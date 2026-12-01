public class Caterer extends Vendor { // cost depends on how many guests are coming
    private double pricePerPlate;

    public Caterer(String name, String phone, double pricePerPlate) {
        super(name, phone); // Vendor handles the name and phone
        setPricePerPlate(pricePerPlate);
    } // end Caterer(String name, String phone, double pricePerPlate)

    public void setPricePerPlate(double pricePerPlate) {
        if (pricePerPlate < 0) {
            System.out.println("Price per plate cannot be negative.");
        } // end if
        else {
            this.pricePerPlate = pricePerPlate;
        } // end else
    } // end setPricePerPlate(double pricePerPlate)

    public double getPricePerPlate() {
        return pricePerPlate;
    } // end getPricePerPlate()

    public double calculateCost(int guestCount) {
        return pricePerPlate * guestCount; // updates automatically when RSVPs change
    } // end calculateCost(int guestCount)

    public String getType() {
        return "caterer";
    } // end getType()

    public boolean countsTowardFoodMinimum() {
        return true; // catering counts toward the venue food minimum
    } // end countsTowardFoodMinimum()

    public String toFileString() {
        return getType() + "," + getName() + "," + getPhone() + "," + pricePerPlate;
    } // end toFileString()
} // end Caterer
