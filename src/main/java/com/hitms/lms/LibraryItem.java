package com.hitms.lms;

/**
 * A general item that the library can lend.
 */
public abstract class LibraryItem {
    private final String title;

    /**
     * Creates an item with the given title.
     *
     * @param title the title of the item
     */
    protected LibraryItem(String title) {
        this.title = title;
    }

    /**
     * Gets the title of this item.
     *
     * @return the title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Gets how long this item can be borrowed.
     *
     * @return the loan period in days
     */
    public abstract int getLoanPeriodDays();
}
