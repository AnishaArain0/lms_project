# Lab 14 - Post-Lab Answers and Viva Notes

**Q1. Which design pattern was most useful, and why?**
The Factory pattern. LibraryItemFactory creates books and magazines in one place, so the rest of the code does not need to know how each item is built. A new item type needs a new class and one change in the factory.

**Q2. What was the most significant defect, and how did testing help?**
returnBook accepted a book that had never been added and created a new entry for it, and addBook accepted negative copies. Edge-case tests exposed both problems. I added validation and ran the tests again to confirm the fix.

**Q3. What would you refactor or add next?**
I would save data in a database because it is currently lost when the program closes. I would also add member records, due dates for each loan and a simple menu or GUI.

## Quick viva points
- Modularity: each class has one job.
- Error handling: BookUnavailableException is checked; invalid input throws IllegalArgumentException.
- Factory: LibraryItemFactory. Observer: OverdueNotifier and OverdueListener.
- Testing: JUnit 5. CI: GitHub Actions runs mvn test on every push.
