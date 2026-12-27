package com.hitms.lms;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/** Unit tests for LibraryService. */
class LibraryServiceTest {
    private LibraryService service;

    @BeforeEach
    void setUp() {
        service = new LibraryService(); // fresh catalogue for every test
    }

    // Task 1: basic tests
    @Test
    void addBookIncreasesCopies() {
        assertEquals(3, service.addBook("Clean Code", 3));
    }

    @Test
    void issueBookDecreasesCopies() throws BookUnavailableException {
        service.addBook("Clean Code", 2);
        assertEquals(1, service.issueBook("Clean Code"));
    }

    @Test
    void returnBookIncreasesCopies() throws BookUnavailableException {
        service.addBook("Clean Code", 1);
        service.issueBook("Clean Code");
        assertEquals(1, service.returnBook("Clean Code"));
    }

    // Task 2: edge cases
    @Test
    void issueBookThrowsWhenUnavailable() {
        service.addBook("Clean Code", 0);
        assertThrows(BookUnavailableException.class, () -> service.issueBook("Clean Code"));
    }

    @Test
    void issueUnknownBookThrows() {
        assertThrows(BookUnavailableException.class, () -> service.issueBook("Never Added"));
    }

    @Test
    void addNegativeCopiesThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.addBook("Clean Code", -5));
    }

    @Test
    void returnUnknownBookThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.returnBook("Never Added"));
    }
}
