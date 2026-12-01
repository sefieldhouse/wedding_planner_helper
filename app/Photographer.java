public class Photographer extends Vendor {
    private double hourlyRate;
    private int hours;

    public Photographer(String name, String phone, double hourlyRate, int hours) {
        super(name, phone); // Vendor handles the name and phone
        setHourlyRate(hourlyRate);
        setHours(hours);
    } // end Photographer(String name, String phone, double hourlyRate, int hours)

    public void setHourlyRate(double hourlyRate) {
        if (hourlyRate < 0) {
            System.out.println("Hourly rate cannot be negative.");
        } // end if
        else {
            this.hourlyRate = hourlyRate;
        } // end else
    } // end setHourlyRate(double hourlyRate)

    public void setHours(int hours) {
        if (hours < 0) {
            System.out.println("Hours cannot be negative.");
        } // end if
        else {
            this.hours = hours; // this.hours is the field, hours by itself is the parameter
        } // end else
    } // end setHours(int hours)

    public double getHourlyRate() {
        return hourlyRate;
    } // end getHourlyRate()

    public int getHours() {
        return hours;
    } // end getHours()

    public double calculateCost(int guestCount) {
        return hourlyRate * hours; // ignores guestCount, doesn't matter for photos
    } // end calculateCost(int guestCount)

    public String getType() {
        return "photographer";
    } // end getType()

    public String toFileString() {
        return getType() + "," + getName() + "," + getPhone() + "," + hourlyRate + "," + hours;
    } // end toFileString()
} // end Photographer
