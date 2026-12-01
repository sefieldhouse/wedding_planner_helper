import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class WeddingPlannerApp { // where the magic happens <3 handles menus and user input
    private GuestList guests;
    private Budget budget;
    private SeatingChart chart;
    private Scanner in;
    private FileManager<Guest> guestFile;
    private FileManager<Vendor> vendorFile;
    private FileManager<Table> tableFile;

    public WeddingPlannerApp() {
        guests = new GuestList();
        chart = new SeatingChart();
        in = new Scanner(System.in);
        guestFile = new FileManager<Guest>("guests.csv");
        vendorFile = new FileManager<Vendor>("vendors.csv");
        tableFile = new FileManager<Table>("tables.csv");
    } // end WeddingPlannerApp()

    public void loadAll() throws FileNotFoundException {
        System.out.println("Loading saved data...");
        ArrayList<String> vendorLines = vendorFile.loadLines();

        if (vendorLines.isEmpty()) { // no vendors file means this is a brand new plan
            System.out.println("No saved data found. Starting a new plan.");
            budget = new Budget(readDouble("Total budget: "));
            return;
        } // end if

        budget = new Budget(Double.parseDouble(vendorLines.get(0))); // budget is the first line of vendors.csv
        for (int i = 1; i < vendorLines.size(); i++) { // starting at 1 to skip the budget line
            Vendor v = Vendor.fromFileString(vendorLines.get(i));
            if (v != null) {
                budget.addVendor(v);
            } // end if
        } // end for

        ArrayList<String> guestLines = guestFile.loadLines(); // only reading the file once
        for (int i = 0; i < guestLines.size(); i++) {
            String line = guestLines.get(i); // grabs the line at spot i
            guests.addGuest(Guest.fromFileString(line));
        } // end for

        ArrayList<String> tableLines = tableFile.loadLines(); // only reading the file once
        for (int i = 0; i < tableLines.size(); i++) {
            String line = tableLines.get(i); // grabs the line at spot i
            String[] parts = line.split(",");
            chart.addTable(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]));
        } // end for

        chart.rebuild(guests); // tables are saved empty so this reseats everyone
        System.out.println("Loaded " + guests.getGuests().size() + " guests, " + budget.getVendors().size() + " vendors, " + chart.getTables().size() + " tables.");
    } // end loadAll()

    public void saveAll() throws FileNotFoundException {
        guestFile.save(guests.getGuests());
        vendorFile.save(budget.getVendors(), String.valueOf(budget.getTotalBudget())); // budget goes on the first line
        tableFile.save(chart.getTables());
        System.out.println("Saved!");
    } // end saveAll()

    public void run() throws FileNotFoundException {
        int choice = 0;
        while (choice != 5) { // keeps showing the menu until Save & Quit
            System.out.println();
            System.out.println("=== Wedding Planner Helper ===");
            System.out.println("1. Guests");
            System.out.println("2. Vendors & Budget");
            System.out.println("3. Seating Chart");
            System.out.println("4. Save");
            System.out.println("5. Save & Quit");
            choice = readInt("Choose: ");

            if (choice == 1) {
                guestMenu();
            } // end if
            else if (choice == 2) {
                vendorMenu();
            } // end else if
            else if (choice == 3) {
                seatingMenu();
            } // end else if
            else if (choice == 4 || choice == 5) { // both save, 5 also ends the loop
                saveAll();
            } // end else if
            else {
                System.out.println("Please choose 1-5.");
            } // end else
        } // end while
        System.out.println("Goodbye!");
    } // end run()

    public void guestMenu() {
        int choice = 0;
        while (choice != 7) {
            System.out.println();
            System.out.println("--- Guests ---");
            System.out.println("1. Add guest");
            System.out.println("2. Update RSVP");
            System.out.println("3. View all guests");
            System.out.println("4. View pending RSVPs");
            System.out.println("5. Meal counts");
            System.out.println("6. Remove guest");
            System.out.println("7. Back");
            choice = readInt("Choose: ");

            if (choice == 1) {
                System.out.print("Guest name: ");
                String name = in.nextLine().trim();
                if (name.isBlank()) { // checking here so a blank guest never gets made
                    System.out.println("Name cannot be blank.");
                } // end if
                else {
                    boolean plusOne = readChoice("Plus one? (y/n): ", new String[] {"y", "n"}).equals("y");
                    if (guests.addGuest(new Guest(name, plusOne))) {
                        System.out.println("Added " + name + " (RSVP: PENDING).");
                    } // end if
                    else {
                        System.out.println("A guest named \"" + name + "\" already exists.");
                    } // end else
                } // end else
            } // end if
            else if (choice == 2) {
                System.out.print("Guest name: ");
                String name = in.nextLine().trim();
                Guest g = guests.findGuest(name);
                if (g == null) {
                    System.out.println("No guest named \"" + name + "\" found.");
                } // end if
                else {
                    String answer = readChoice("RSVP (yes/no): ", new String[] {"yes", "no"});
                    if (answer.equals("yes")) {
                        g.setRsvp(RSVPStatus.YES);
                        g.setMeal(readChoice("Meal (chicken/pasta/veggie): ", new String[] {"chicken", "pasta", "veggie"}));
                    } // end if
                    else {
                        chart.removeFromTable(g);
                        g.setRsvp(RSVPStatus.NO); // take their seat away if they said no
                    } // end else
                    System.out.println("Updated! " + guests.countAttending() + " guests attending.");
                } // end else
            } // end else if
            else if (choice == 3) {
                guests.printAll();
            } // end else if
            else if (choice == 4) {
                guests.printPending();
            } // end else if
            else if (choice == 5) {
                guests.printMealCounts();
            } // end else if
            else if (choice == 6) {
                System.out.print("Guest name: ");
                String name = in.nextLine().trim();
                Guest g = guests.findGuest(name);
                if (g == null) {
                    System.out.println("No guest named \"" + name + "\" found.");
                } // end if
                else {
                    chart.removeFromTable(g);
                    guests.removeGuest(name);
                    System.out.println("Removed " + g.getName() + ".");
                } // end else
            } // end else if
            else if (choice != 7) {
                System.out.println("Please choose 1-7.");
            } // end else if
        } // end while
    } // end guestMenu()

    public void vendorMenu() {
        int choice = 0;
        while (choice != 5) {
            System.out.println();
            System.out.println("--- Vendors & Budget ---");
            System.out.println("1. Add vendor");
            System.out.println("2. View budget report");
            System.out.println("3. Remove vendor");
            System.out.println("4. Change total budget");
            System.out.println("5. Back");
            choice = readInt("Choose: ");

            if (choice == 1) {
                Vendor v = addVendorPrompt();
                budget.addVendor(v);
                System.out.println("Added " + v.getName() + " (" + Budget.money(v.calculateCost(guests.countAttending())) + ").");
            } // end if
            else if (choice == 2) {
                budget.printReport(guests.countAttending());
            } // end else if
            else if (choice == 3) {
                System.out.print("Vendor name: ");
                String name = in.nextLine().trim();
                if (budget.removeVendor(name)) { // returns true if it found them
                    System.out.println("Removed " + name + ".");
                } // end if
                else {
                    System.out.println("No vendor named \"" + name + "\" found.");
                } // end else
            } // end else if
            else if (choice == 4) {
                budget.setTotalBudget(readDouble("New total budget: "));
                System.out.println("Budget is now " + Budget.money(budget.getTotalBudget()) + ".");
            } // end else if
            else if (choice != 5) {
                System.out.println("Please choose 1-5.");
            } // end else if
        } // end while
    } // end vendorMenu()

    public void seatingMenu() {
        int choice = 0;
        while (choice != 5) {
            System.out.println();
            System.out.println("--- Seating Chart ---");
            System.out.println("1. Add table");
            System.out.println("2. Assign guest to table");
            System.out.println("3. View seating chart");
            System.out.println("4. View unseated guests");
            System.out.println("5. Back");
            choice = readInt("Choose: ");

            if (choice == 1) {
                int number = readInt("Table number: ");
                int capacity = readInt("Capacity: ");
                if (chart.addTable(number, capacity)) {
                    System.out.println("Added Table " + number + " (" + capacity + " seats).");
                } // end if
            } // end if
            else if (choice == 2) {
                System.out.print("Guest name: ");
                String name = in.nextLine().trim();
                Guest g = guests.findGuest(name);
                if (g == null) {
                    System.out.println("No guest named \"" + name + "\" found.");
                } // end if
                else {
                    chart.assignGuest(g, readInt("Table number: "));
                } // end else
            } // end else if
            else if (choice == 3) {
                chart.printChart();
            } // end else if
            else if (choice == 4) {
                chart.printUnseated(guests);
            } // end else if
            else if (choice != 5) {
                System.out.println("Please choose 1-5.");
            } // end else if
        } // end while
    } // end seatingMenu()

    public Vendor addVendorPrompt() {
        String type = readChoice("Vendor type (caterer/photographer/dj/venue/florist): ", new String[] {"caterer", "photographer", "dj", "venue", "florist"});
        System.out.print("Name: ");
        String name = in.nextLine().trim();
        System.out.print("Phone: ");
        String phone = in.nextLine().trim();

        if (type.equals("caterer")) {
            return new Caterer(name, phone, readDouble("Price per plate: ")); // only asks what that vendor type needs
        } // end if
        else if (type.equals("photographer")) {
            return new Photographer(name, phone, readDouble("Hourly rate: "), readInt("Hours: "));
        } // end else if
        else if (type.equals("dj")) {
            return new DJ(name, phone, readDouble("Flat fee: "), readDouble("Overtime rate: "), readInt("Overtime hours: "));
        } // end else if
        else if (type.equals("venue")) {
            return new Venue(name, phone, readDouble("Rental fee: "), readDouble("Food and drink minimum: "));
        } // end else if
        else {
            return new Florist(name, phone, readDouble("Price per arrangement: "), readInt("Number of arrangements: "));
        } // end else
    } // end addVendorPrompt()

    public int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = in.nextLine().trim();
            if (line.matches("-?\\d+")) { // only digits (and maybe a minus) so parseInt never crashes
                return Integer.parseInt(line);
            } // end if
            System.out.println("Please enter a whole number.");
        } // end while
    } // end readInt(String prompt)

    public double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = in.nextLine().trim();
            if (line.matches("-?\\d+(\\.\\d+)?")) { // digits with an optional decimal
                return Double.parseDouble(line);
            } // end if
            System.out.println("Please enter a number.");
        } // end while
    } // end readDouble(String prompt)

    public String readChoice(String prompt, String[] options) {
        while (true) {
            System.out.print(prompt);
            String line = in.nextLine().trim().toLowerCase();
            for (int i = 0; i < options.length; i++) {
                String option = options[i];
                if (line.equals(option)) { // asks again if it is not one of the options
                    return option;
                } // end if
            } // end for
            System.out.println("Please choose one of: " + String.join(", ", options));
        } // end while
    } // end readChoice(String prompt, String[] options)

    public static void main(String[] args) throws FileNotFoundException {
        WeddingPlannerApp app = new WeddingPlannerApp();
        app.loadAll(); // load first so the saved data is there
        app.run();
    } // end main(String[] args)
} // end WeddingPlannerApp
