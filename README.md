# Automated Teller Machine (ATM) Simulator

A Java desktop application that simulates basic ATM workflows using Swing and a MySQL database. This is a learning project focused on Java OOP, event-driven interfaces, JDBC and SQL-backed transaction records.

## Features

- Three-step account registration that creates a simulated card number and PIN.
- Card-number and PIN login.
- Deposit and custom-amount cash withdrawal screens.
- Fast Cash with preset withdrawal amounts (₹100–₹10,000).
- Withdrawal balance checks and insufficient-balance messages.
- Balance enquiry calculated from deposit and withdrawal records.
- Mini statement showing up to five recent transaction records, a masked card number and a calculated balance.
- PIN change with confirmation.

## Technology

| Layer | Technology |
| --- | --- |
| Desktop UI | Java Swing / AWT |
| Data access | JDBC |
| Database | MySQL |
| Build | Maven (Java 23 target) |

## Source layout

```text
src/main/java/org/
├── Login.java
├── SignUp.java, SignUpTwo.java, SignUpThree.java
├── Transactions.java
├── Deposit.java, Withdrawal.java, FastCash.java
├── BalanceEnquiry.java, MiniStatement.java, PinChange.java
└── Connect.java
src/main/resources/icons/
pom.xml
```

Each workflow has a dedicated screen class. `Transactions` is the navigation hub after login, and `Connect` opens the JDBC database connection.

## Local setup

The repository contains the Java source and UI assets, but it is **not yet a one-command runnable demo**: a local MySQL server and account are required. Maven declares MySQL Connector/J and LGoodDatePicker, and the included schema was derived from the SQL used by the source.

1. Install JDK 23, Maven, and a local MySQL server.
2. Clone and open the Maven project in an IDE.

   ```bash
   git clone https://github.com/Kingo9/Automated_Teller_Machine.git
   cd Automated_Teller_Machine
   ```

3. Run `mvn compile` to resolve the declared dependencies and compile the project.
4. Create the disposable local test database with `mysql -u YOUR_ADMIN_USER -p < database/schema.sql`, then use a separate local user with access to `atm_demo`. The schema mirrors the column order and names expected by the existing source.
5. Set the environment variables `ATM_DB_URL`, `ATM_DB_USER` and `ATM_DB_PASSWORD` in your IDE run configuration (for example `ATM_DB_URL=jdbc:mysql://localhost:3306/atm_demo`). Use a dedicated local account and do not commit real credentials.
6. Once the dependency, schema and database connection are configured, run the desktop entry point `org.Login` in your IDE.

## Suggested manual demo

Use fictional account details only. These are steps to verify once local setup is complete, not a recorded test result.

1. Register a test account and log in with its generated card number and PIN.
2. Deposit ₹1,000 and check the balance.
3. Withdraw ₹300 and check that the new balance is ₹700.
4. Attempt to withdraw more than the available balance and check the error message.
5. Make a preset Fast Cash withdrawal and inspect the mini statement.
6. Change the PIN and test login with the new PIN.

## Current limitations and next steps

- Add automated schema/seed validation and use a proper datetime column instead of legacy date strings (which are sorted lexicographically).
- Use parameterized SQL and secure authentication/storage rather than the current prototype patterns. Database configuration is now read from environment variables.
- Add tests for transaction validation, balance calculation and error cases.

This is an educational simulation, **not production banking software**. Do not connect it to real financial systems or enter genuine personal or financial information. End-to-end execution has not been verified from a clean clone. If previously committed database credentials were real, rotate them; removing them from the current source does not erase Git history.

