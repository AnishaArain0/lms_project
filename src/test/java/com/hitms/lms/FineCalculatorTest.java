package com.hitms.lms;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Regression tests: behaviour must stay the same after refactoring. */
class FineCalculatorTest {
    private final FineCalculator calculator = new FineCalculator();

    @Test
    void noFineWhenNotOverdue() {
        assertEquals(0.0, calculator.calculateFine(0));
    }

    @Test
    void noFineOnLastGraceDay() {
        assertEquals(0.0, calculator.calculateFine(5));
    }

    @Test
    void fineStartsAfterGracePeriod() {
        assertEquals(0.5, calculator.calculateFine(6));
    }

    @Test
    void fineIncreasesPerDay() {
        assertEquals(5.0, calculator.calculateFine(15));
    }

    @Test
    void fineIsCappedAtMaximum() {
        assertEquals(20.0, calculator.calculateFine(100));
    }
}
