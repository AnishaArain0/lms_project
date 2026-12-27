package com.hitms.lms;

/**
 * A book in the library.
 */
public class Book extends LibraryItem {

    /**
     * Creates a book with the given title.
     *
     * @param title the title of the book
     */
    public Book(String title) {
        super(title);
    }

    /**
     * Gets the loan period of a book.
     *
     * @return 14 days
     */
    @Override
    public int getLoanPeriodDays() {
        return 14;
    }
}
