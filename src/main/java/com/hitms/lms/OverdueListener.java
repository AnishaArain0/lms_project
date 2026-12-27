package com.hitms.lms;

/**
 * Receives notifications about overdue items (Observer pattern).
 */
public interface OverdueListener {

    /**
     * Called when an item is overdue.
     *
     * @param message details of the overdue item
     */
    void onOverdue(String message);
}
