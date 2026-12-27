package com.hitms.lms;

/** Calculates the fine for an overdue library item (refactored). */
public class FineCalculator {
    private static final int GRACE_PERIOD_DAYS = 5;
    private static final double FINE_PER_DAY = 0.5;
    private static final double MAX_FINE = 20.0;

    /** Creates a fine calculator. */
    public FineCalculator() {
    }

    /**
     * Calculates the fine for an overdue item.
     *
     * @param daysOverdue days past the due date
     * @return the fine amount
     */
    public double calculateFine(int daysOverdue) {
        int chargeableDays = chargeableDays(daysOverdue);
        double fine = chargeableDays * FINE_PER_DAY;
        return capFine(fine);
    }

    // Days left after removing the grace period
    private int chargeableDays(int daysOverdue) {
        return Math.max(0, daysOverdue - GRACE_PERIOD_DAYS);
    }

    // The fine can never exceed the maximum
    private double capFine(double fine) {
        return Math.min(fine, MAX_FINE);
    }
}
