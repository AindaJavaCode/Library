# Drumcondra Library

A command-line library system built with Java, JDBC and PostgreSQL. Customers can create an account, search the catalogue, borrow and return books, and see what is currently on loan to them.

The project focuses on back-end fundamentals and secure coding: parameterised SQL, salted and peppered Argon2id password hashing, and ownership checks on returns.

## Features

- Register with a validated username, password and email address
- Log in, with a limit of three failed attempts
- Search by part of a title or author name (case-sensitive; an empty search lists every book)
- View page count, author, rarity and availability for each result
- Borrow an available book from the search results
- View and return your own loans

Administrator features are not yet implemented.

## Security design

| Risk | Mitigation |
|---|---|
| SQL injection | Every query uses a `PreparedStatement`, with user input bound as parameters |
| Password cracking after a database leak | Argon2id (15 MiB, 2 iterations, parallelism 1) with a random salt per password |
| Database leaked on its own | A secret pepper is read from an environment variable and never stored in the database or repository |
| Repeated password guessing | The program exits after three failed logins |
| Revealing which usernames exist at login | Unknown usernames and wrong passwords get the same message |
| Returning someone else's book | The `UPDATE` only matches a book on loan to the logged-in customer |

## Example

```
BOOK ID : 1
Book Name : The Hobbit
Number of Pages : 310
Author : J.R.R. Tolkien
Is this a rare book? : No
Is this book currently borrowed : This book is not currently borrowed and is available

Would you like to borrow one of the displayed books? (Y/N) :
```

## Project structure

```
src/
├── main/       Entry point
├── menu/       Console menus and input handling
├── service/    Authentication, validation and session
├── dao/        Database access with JDBC
├── model/      Domain objects
├── util/       Database connection
└── psw4j.properties    Argon2id settings
schema.sql      PostgreSQL schema
```

## Getting started

### Prerequisites

- JDK 17 or later
- PostgreSQL 17 or later
- These JARs, available from Maven Central:
    - `password4j` 1.8.4
    - `slf4j-api` and `slf4j-simple` 2.0.x
    - `jbcrypt` 0.4 (needed to compile; passwords are hashed with Argon2id)

The PostgreSQL JDBC driver is included in the repository.

### 1. Create the database

```bash
git clone https://github.com/AindaJavaCode/Library.git
cd Library
createdb -U postgres Library
psql -U postgres -d Library -f schema.sql
```

The schema contains no books. To add some, run this in `psql -U postgres -d Library`:

```sql
INSERT INTO books (book_name, num_pages, book_author, is_rare, is_borrowed)
VALUES ('The Hobbit', 310, 'J.R.R. Tolkien', false, false),
       ('Dubliners', 224, 'James Joyce', true, false);
```

### 2. Configure

Set the database URL, username and password in `src/util/DBConnection.java` to match your installation.

Set the password pepper to a long random secret:

```bash
export PASSWORD_PEPPER="your-long-random-secret"     # macOS / Linux
$env:PASSWORD_PEPPER="your-long-random-secret"       # Windows PowerShell
```

Keep this value safe. Existing passwords stop working if it changes.

### 3. Run

**IntelliJ IDEA:** add the JARs under *Project Structure → Modules → Dependencies*, add `PASSWORD_PEPPER` to the run configuration, and run `main.Main`.

**Terminal (macOS / Linux):** place the downloaded JARs in a `lib/` folder, then run:

```bash
javac -d out -cp "lib/*:postgresql-42.7.13.jar" $(find src -name "*.java")
cp src/psw4j.properties out/
java -cp "out:lib/*:postgresql-42.7.13.jar" main.Main
```

## Planned improvements

- Move database credentials into environment variables
- Make borrowing a single atomic update, so simultaneous requests cannot both succeed
- Add database constraints for unique usernames and emails
- Hide passwords as they are typed
- Update the password policy to favour length over character rules
- Adopt Maven for dependency management and add unit tests
- Build the administrator features