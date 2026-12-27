package com.hitms.lms;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/** Tests for overdue notifications. */
class OverdueNotifierTest {

    @Test
    void notifiesWhenOverdue() {
        List<String> messages = new ArrayList<>();
        OverdueNotifier notifier = new OverdueNotifier();
        notifier.addListener(messages::add);

        assertTrue(notifier.checkLoan(new Book("Java"), 22));
        assertEquals("'Java' is 8 days overdue. Fine: 1.5", messages.get(0));
    }

    @Test
    void noNotificationOnDueDay() {
        List<String> messages = new ArrayList<>();
        OverdueNotifier notifier = new OverdueNotifier();
        notifier.addListener(messages::add);

        assertFalse(notifier.checkLoan(new Book("Java"), 14));
        assertTrue(messages.isEmpty());
    }
}
