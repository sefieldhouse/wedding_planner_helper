public class DJ extends Vendor {
    private double flatFee;
    private double overtimeRate;
    private int overtimeHours;

    public DJ(String name, String phone, double flatFee, double overtimeRate, int overtimeHours) {
        super(name, phone); // Vendor handles the name and phone, "super" calls parent class's constructor
        setFlatFee(flatFee);
        setOvertimeRate(overtimeRate);
        setOvertimeHours(overtimeHours);
    } // end DJ(String name, String phone, double flatFee, double overtimeRate, int overtimeHours)

    public void setFlatFee(double flatFee) {
        if (flatFee < 0) {
            System.out.println("Flat fee cannot be negative.");
        } // end if
        else {
            this.flatFee = flatFee;
        } // end else
    } // end setFlatFee(double flatFee)

    public void setOvertimeRate(double overtimeRate) {
        if (overtimeRate < 0) {
            System.out.println("Overtime rate cannot be negative.");
        } // end if
        else {
            this.overtimeRate = overtimeRate;
        } // end else
    } // end setOvertimeRate(double overtimeRate)

    public void setOvertimeHours(int overtimeHours) {
        if (overtimeHours < 0) {
            System.out.println("Overtime hours cannot be negative.");
        } // end if
        else {
            this.overtimeHours = overtimeHours;
        } // end else
    } // end setOvertimeHours(int overtimeHours)

    public double getFlatFee() {
        return flatFee;
    } // end getFlatFee()

    public double getOvertimeRate() {
        return overtimeRate;
    } // end getOvertimeRate()

    public int getOvertimeHours() {
        return overtimeHours;
    } // end getOvertimeHours()

    public double calculateCost(int guestCount) {
        return flatFee + overtimeRate * overtimeHours; // flat fee plus any extra hours
    } // end calculateCost(int guestCount)

    public String getType() {
        return "dj";
    } // end getType()

    public String toFileString() {
        return getType() + "," + getName() + "," + getPhone() + "," + flatFee + "," + overtimeRate + "," + overtimeHours;
    } // end toFileString()
} // end DJ
