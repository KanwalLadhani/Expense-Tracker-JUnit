# Expense Tracker — JUnit 5 Edition

A Java desktop expense tracker built with Swing and SQLite, extended with a dedicated business logic layer and unit tested using **JUnit 5**.

This project is part of a structured Java learning roadmap — each milestone builds on the last, moving from console apps to GUI apps to database-backed apps to fully tested, Maven-managed applications.

## What's new in this version

The previous version of this app mixed business logic (calculations, validation) directly into `DatabaseManager`, which made it impossible to unit test without a live database connection.

This version extracts that logic into a new, pure Java class — **`ExpenseService`** — with zero database dependency. That separation is what makes the 16 unit tests in this repo possible.

## Architecture

src/main/java/

├── Transaction.java        → Data model

├── ExpenseService.java     → Business logic (validation, calculations, filtering) — fully unit tested

├── DatabaseManager.java    → SQLite data access layer

└── ExpenseApp.java         → Swing GUI

src/test/java/

└── ExpenseServiceTest.java → 16 JUnit 5 tests covering ExpenseService

## What's tested

`ExpenseServiceTest.java` covers:

- **Validation** — amount and category rules, including edge cases (zero, negative, null, empty strings)
- **Calculations** — total income, total expense, balance, category breakdowns
- **Filtering** — filtering transactions by type and category

All 16 tests run independently of the database, in milliseconds.

## Tech stack

- Java 17
- Apache Maven
- JUnit 5 (Jupiter)
- SQLite (via `sqlite-jdbc`)
- Java Swing

## Running the tests

```bash
mvn test
```

## Running the app

```bash
mvn exec:java
```

---

**Author:** [Kanwal Ladhani](https://github.com/KanwalLadhani) | [LinkedIn](https://www.linkedin.com/in/kanwal-ladhani/)
