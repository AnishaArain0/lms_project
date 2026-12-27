package com.hitms.lms;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/** Tests for the Factory pattern. */
class LibraryItemFactoryTest {

    @Test
    void createsBook() {
        assertEquals(14, LibraryItemFactory.create("book", "Java").getLoanPeriodDays());
    }

    @Test
    void unknownTypeThrows() {
        assertThrows(IllegalArgumentException.class, () -> LibraryItemFactory.create("dvd", "X"));
    }
}
