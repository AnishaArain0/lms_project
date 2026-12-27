package com.hitms.lms;

/**
 * Runs a short demonstration of the library system.
 */
public final class Main {

    private Main() {
    }

    /**
     * Program entry point.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        LibraryService service = new LibraryService();
        LibraryItem book = LibraryItemFactory.create("book", "Clean Code");

        System.out.println("Added: " + book.getTitle() + ", copies = " + service.addBook(book.getTitle(), 1));
        System.out.println("Loan period: " + book.getLoanPeriodDays() + " days");
        try {
            System.out.println("Issued, copies left = " + service.issueBook(book.getTitle()));
            service.issueBook(book.getTitle());
        } catch (BookUnavailableException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println("Returned, copies = " + service.returnBook(book.getTitle()));

        OverdueNotifier notifier = new OverdueNotifier();
        notifier.addListener(message -> System.out.println("NOTIFICATION: " + message));
        notifier.checkLoan(book, 22);
    }
}
