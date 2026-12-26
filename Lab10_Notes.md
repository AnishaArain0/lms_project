# Lab 10 Notes

## Reflection Notes
The CI log showed the name of the failing test, the expected and actual values, and the line number. This made it possible to find the wrong assertion without guessing. After the fix was pushed, the pipeline ran again and confirmed that all tests passed.

## Post-Lab Questions
**Q1. What problem does continuous integration solve for a team?**
It builds and tests every pushed change automatically, so errors caused by combining different members' work are found early, while they are still easy to fix.

**Q2. Why run the same mvn test command locally and in CI?**
The results can be compared directly. A problem can be caught before pushing, and if CI fails but the local run passes, the difference is likely in the environment or in files that were not committed.

**Q3. What would you add to move to continuous deployment?**
A packaging step (mvn package) and a deploy job that runs only after the tests pass on main, which releases the JAR or deploys it to a server. Passwords and tokens would be stored in GitHub Secrets.
