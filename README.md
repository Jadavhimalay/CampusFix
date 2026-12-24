# CampusFix

[![CampusFix checks](https://github.com/Jadavhimalay/CampusFix/actions/workflows/campusfix.yml/badge.svg)](https://github.com/Jadavhimalay/CampusFix/actions/workflows/campusfix.yml)

CampusFix is a Java Swing desktop application for reporting and tracking campus repairs. A student receives a ticket code, an administrator assigns the work, and staff record progress until the issue is resolved.

![Example ticket CF-42 for a leaking tap, from submission through feedback](docs/workflow.svg)

## What each user can do

| Role | Tasks |
| --- | --- |
| Student | Register, describe an issue, choose a department and priority, track a ticket and rate a completed repair. |
| Administrator | Review incoming tickets, assign staff and check complaint totals by status. |
| Staff | View assigned work, update a ticket and add notes to its history. |

## Run locally

Use Maven 3.9+, MySQL 8.4 and a JDK matching the compiler level in [pom.xml](pom.xml). The reference project uses JDK 26. Check the Java installation Maven sees with `mvn -v`.

1. Open the folder containing `pom.xml` in your IDE.
2. For a new installation, create an empty MySQL database named `campusfix_db`. Select it in MySQL Workbench and run [Database.sql](src/main/java/com/campusfix/Database.sql) once. It supplies sample departments. If you already have a working database, keep it and review the schema separately.
3. Configure [DatabaseConnection](src/main/java/com/campusfix/config/DatabaseConnection.java) for your local database. With the environment-based configuration, use these variables in the IDE run configuration for each entry point.

   | Variable | Value |
   | --- | --- |
   | CAMPUSFIX_DB_USER | Local application database username |
   | CAMPUSFIX_DB_PASSWORD | Password for that account |
   | CAMPUSFIX_DB_URL | Optional override for the default localhost JDBC URL |

4. Run `mvn test-compile` from the project folder. Use the IDE's **Run** action on the following classes.

   | Entry point | When to run |
   | --- | --- |
   | `com.campusfix.main.DatabaseConnectionTest` | Check the connection before starting. |
   | `com.campusfix.main.CreateTestAccounts` | Create an admin and staff account for a fresh demo. |
   | `com.campusfix.ui.WelcomeScreen` | Open the desktop app. Choose Student and register to file a ticket. |

## Try a repair from start to finish

Use demo accounts. Report a leaking tap in Lab 2 under **Plumbing**, select **Facilities** and save the ticket code. As an administrator, assign it to a staff member. With the staff account, record the repair and mark it resolved. Return to the student account to check the history and leave feedback.

## Automated checks

Run from PowerShell after compilation.

```powershell
java -cp "target/classes;target/test-classes" com.campusfix.CampusFixChecks
```

On Linux or macOS, replace the semicolon between classpath entries with a colon. The [workflow](.github/workflows/campusfix.yml) compiles the project and runs checks on complaint defaults, feedback validation and password verification. The Swing interface and live MySQL workflow require separate manual testing.

## Code guide

| Package | Responsibility |
| --- | --- |
| [ui](src/main/java/com/campusfix/ui) | Swing screens and dashboards |
| [model](src/main/java/com/campusfix/model) | Users, complaints, departments and feedback |
| [dao](src/main/java/com/campusfix/dao) | JDBC queries and database transactions |
| [service](src/main/java/com/campusfix/service) | Login and password handling |
| [config](src/main/java/com/campusfix/config) | Database connection |

Keep credentials, personal records and database exports outside this repository.
