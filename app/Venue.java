public class Venue extends Vendor {
    private double rentalFee;
    private double foodDrinkMinimum; // some venues make you spend a minimum on food and drinks, like Aberdeen Manor

    public Venue(String name, String phone, double rentalFee, double foodDrinkMinimum) {
        super(name, phone); // Vendor handles the name and phone
        setRentalFee(rentalFee); // rejects a bad fee, forces the validity check
        setFoodDrinkMinimum(foodDrinkMinimum);
    } // end Venue(String name, String phone, double rentalFee, double foodDrinkMinimum)

    public void setRentalFee(double rentalFee) {
        if (rentalFee < 0) {
            System.out.println("Rental fee cannot be negative.");
        } // end if
        else {
            this.rentalFee = rentalFee;
        } // end else
    } // end setRentalFee(double rentalFee)

    public void setFoodDrinkMinimum(double foodDrinkMinimum) {
        if (foodDrinkMinimum < 0) {
            System.out.println("Food and drink minimum cannot be negative.");
        } // end if
        else {
            this.foodDrinkMinimum = foodDrinkMinimum;
        } // end else
    } // end setFoodDrinkMinimum(double foodDrinkMinimum)

    public double getRentalFee() {
        return rentalFee; // the minimum gets checked in Budget, not added here
    } // end getRentalFee()

    public double getFoodDrinkMinimum() {
        return foodDrinkMinimum;
    } // end getFoodDrinkMinimum()

    public double calculateCost(int guestCount) {
        return rentalFee;
    } // end calculateCost(int guestCount)

    public String getType() {
        return "venue";
    } // end getType()

    public String toFileString() {
        return getType() + "," + getName() + "," + getPhone() + "," + rentalFee + "," + foodDrinkMinimum;
    } // end toFileString()
} // end Venue
