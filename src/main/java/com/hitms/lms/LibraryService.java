package com.hitms.lms;

import java.util.HashMap;
import java.util.Map;

/**
 * Manages the library catalogue: adding, issuing and returning books.
 * Each title is stored with the number of copies available.
 */
public class LibraryService {
    // title -> copies available
    private final Map<String, Integer> catalogue = new HashMap<>();

    /**
     * Creates a library service with an empty catalogue.
     */
    public LibraryService() {
    }

    /**
     * Adds copies of a book to the catalogue.
     *
     * @param title  the title of the book to add
     * @param copies the number of copies to add, zero or more
     * @return the number of copies available after adding
     * @throws IllegalArgumentException if copies is negative
     */
    public int addBook(String title, int copies) {
        if (copies < 0) {
            throw new IllegalArgumentException("Copies cannot be negative.");
        }
        catalogue.merge(title, copies, Integer::sum);
        return catalogue.get(title);
    }

    /**
     * Issues one copy of the given title from the catalogue.
     *
     * @param title the title of the book to issue
     * @return the number of copies remaining after the issue
     * @throws BookUnavailableException if no copies of title are available
     */
    public int issueBook(String title) throws BookUnavailableException {
        if (catalogue.getOrDefault(title, 0) <= 0) {
            throw new BookUnavailableException("'" + title + "' has no copies available.");
        }
        catalogue.merge(title, -1, Integer::sum);
        return catalogue.get(title);
    }

    /**
     * Returns one copy of a book to the catalogue.
     *
     * @param title the title of the book being returned
     * @return the number of copies available after the return
     * @throws IllegalArgumentException if the title is not in the catalogue
     */
    public int returnBook(String title) {
        if (!catalogue.containsKey(title)) {
            throw new IllegalArgumentException("'" + title + "' is not in the catalogue.");
        }
        catalogue.merge(title, 1, Integer::sum);
        return catalogue.get(title);
    }
}
