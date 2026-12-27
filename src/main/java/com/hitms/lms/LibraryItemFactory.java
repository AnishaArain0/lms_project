package com.hitms.lms;

/**
 * Creates library items from a type name.
 */
public final class LibraryItemFactory {

    private LibraryItemFactory() {
    }

    /**
     * Creates a new item of the requested type.
     *
     * @param type  "book" or "magazine" (not case sensitive)
     * @param title the title of the item
     * @return the new item
     * @throws IllegalArgumentException if the type is unknown
     */
    public static LibraryItem create(String type, String title) {
        if ("book".equalsIgnoreCase(type)) {
            return new Book(title);
        }
        if ("magazine".equalsIgnoreCase(type)) {
            return new Magazine(title);
        }
        throw new IllegalArgumentException("Unknown item type: " + type);
    }
}
