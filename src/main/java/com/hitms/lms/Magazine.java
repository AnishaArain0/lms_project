package com.hitms.lms;

/**
 * A magazine in the library.
 */
public class Magazine extends LibraryItem {

    /**
     * Creates a magazine with the given title.
     *
     * @param title the title of the magazine
     */
    public Magazine(String title) {
        super(title);
    }

    /**
     * Gets the loan period of a magazine.
     *
     * @return 7 days
     */
    @Override
    public int getLoanPeriodDays() {
        return 7;
    }
}
