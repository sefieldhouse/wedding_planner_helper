import java.io.File; // represents a file on the computer
import java.io.FileNotFoundException; 
import java.io.PrintWriter; // writes text to a file
import java.util.ArrayList; 
import java.util.Scanner;

public class FileManager<T extends Saveable> { // T is a placeholder for Guest, Vendor, or Table
    private String filename;

    public FileManager(String filename) {
        this.filename = filename;
    } // end FileManager(String filename)

    public void save(ArrayList<T> items) throws FileNotFoundException {
        save(items, null); // same thing but no first line
    } // end save(ArrayList<T> items)

    public void save(ArrayList<T> items, String firstLine) throws FileNotFoundException {
        PrintWriter out = new PrintWriter(filename);
        if (firstLine != null) { // used for the budget at the top of vendors.csv
            out.println(firstLine);
        } // end if
        for (int i = 0; i < items.size(); i++) {
            T item = items.get(i); // grabs the item at spot i
            out.println(item.toFileString()); // one item per line
        } // end for
        out.close();
    } // end save(ArrayList<T> items, String firstLine)

    public ArrayList<String> loadLines() throws FileNotFoundException {
        ArrayList<String> lines = new ArrayList<String>();
        File file = new File(filename);
        if (!file.exists()) { // first time running there's no file yet
            return lines;
        } // end if
        Scanner reader = new Scanner(file);
        while (reader.hasNextLine()) {
            String line = reader.nextLine();
            if (!line.isBlank()) { // skips empty lines
                lines.add(line);
            } // end if
        } // end while
        reader.close();
        return lines;
    } // end loadLines()

    public static void main(String[] args) throws FileNotFoundException {
        ArrayList<Guest> guests = new ArrayList<Guest>();
        guests.add(new Guest("Jane Doe", false));
        guests.add(new Guest("John Smith", true));
        guests.add(new Guest("Amy Lee", false));

        FileManager<Guest> fm = new FileManager<Guest>("test_guests.csv");
        fm.save(guests);

        ArrayList<String> lines = fm.loadLines(); // only reading the file once
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i); // grabs the line at spot i
            System.out.println(Guest.fromFileString(line));
        } // end for
        new File("test_guests.csv").delete(); // cleaning up the test file
    } // end main(String[] args)
} // end FileManager
