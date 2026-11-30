public interface Saveable {     // anything that gets written to a file implements this
    String toFileString();  // it doesn't matter if it's a guets, vendor, table, etc.
} // end Saveable
