package com.hitms.lms;

/**
 * Thrown when a requested book has no copies available.
 */
public class BookUnavailableException extends Exception {

    /**
     * Creates the exception with a message describing the problem.
     *
     * @param message the reason the book cannot be issued
     */
    public BookUnavailableException(String message) {
        super(message);
    }
}
