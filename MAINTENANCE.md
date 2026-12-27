# LMS Project - Maintenance Guide

## Requirements
JDK 17 or later and Maven.

## Build
    mvn clean install

## Test
    mvn test

## Run
    java -cp target/classes com.hitms.lms.Main

## API documentation
    mvn javadoc:javadoc
Output: target/site/apidocs/index.html

## Notes for contributors
- All checked exceptions must extend Exception and carry a clear message.
- New LibraryItem subtypes must be registered in LibraryItemFactory.
- The catalogue is kept in memory, so data is lost when the program closes.
- Run mvn test before pushing, and update Javadoc whenever behaviour changes.
- Overdue messages are sent through OverdueListener (Observer pattern).
