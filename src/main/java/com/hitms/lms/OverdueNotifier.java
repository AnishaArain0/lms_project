package com.hitms.lms;

import java.util.ArrayList;
import java.util.List;

/**
 * Checks loans and informs listeners when an item is overdue.
 */
public class OverdueNotifier {
    private final List<OverdueListener> listeners = new ArrayList<>();
    private final FineCalculator fineCalculator = new FineCalculator();

    /** Creates a notifier with no listeners. */
    public OverdueNotifier() {
    }

    /**
     * Registers a listener for overdue notifications.
     *
     * @param listener the listener to add
     */
    public void addListener(OverdueListener listener) {
        listeners.add(listener);
    }

    /**
     * Notifies all listeners if the item was kept longer than its loan period.
     *
     * @param item         the borrowed item
     * @param daysBorrowed number of days since it was borrowed
     * @return true if the item is overdue
     */
    public boolean checkLoan(LibraryItem item, int daysBorrowed) {
        int daysOverdue = daysBorrowed - item.getLoanPeriodDays();
        if (daysOverdue <= 0) {
            return false;
        }
        String message = "'" + item.getTitle() + "' is " + daysOverdue
                + " days overdue. Fine: " + fineCalculator.calculateFine(daysOverdue);
        listeners.forEach(listener -> listener.onOverdue(message));
        return true;
    }
}
