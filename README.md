# Java Console Banking Application

A simple console-based banking application built in Java to manage bank accounts, deposits, withdrawals, and account rules using `BigDecimal` for accurate monetary calculations.

## Features

- **Open Accounts:** Create `SAVINGS` or `CHECKING` accounts with an auto-generated UUID account number.
- **Deposits & Withdrawals:** Handle monetary transactions formatted to 2 decimal places (`RoundingMode.HALF_UP`).
- **Transaction Validation:**
  - Rejects zero or negative amounts.
  - Enforces a maximum single-transaction limit (`50,000.00`).
  - Enforces a minimum balance rule (`200.00`) for `SAVINGS` accounts.
- **Account Listing:** View all created accounts along with holder name, account type, and current balance.

## Project Structure

- `AccountType.java` — Enum defining account types (`SAVINGS`, `CHECKING`) and their rules.
- `Account.java` — Domain model holding account details, balance operations, and validation logic.
- `Bank.java` — Manages the in-memory list of accounts, account creation, and lookup.
- `Interface.java` — CLI entry point containing the interactive menu loop.

## Getting Started

### Prerequisites
- Java Development Kit (JDK) 8 or higher

### Compile and Run
```bash
javac AccountType.java Account.java Bank.java Interface.java
java Interface