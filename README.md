# Java Bank — ATM Interface GUI

A modern desktop Automated Teller Machine (ATM) simulation built with Java Swing, featuring a custom-styled interface, real-time balance tracking, and transaction history logging.

## Features
* **Real-Time Balance Tracking:** Displays live account balance across both the header and main dashboard (`Rs.`).
* **Deposit & Withdrawal:** Processes deposits and cash withdrawals with input validation to prevent negative numbers, invalid text, and overdrafts.
* **Timestamped Transaction History:** Logs every deposit, withdrawal, and PIN change with exact date and time stamps, plus an option to refresh or clear the statement.
* **PIN Management & Session Control:** Allows users to update their 4-digit security PIN with regex validation (`\d{4}`) and safely end their session.
* **Custom Swing UI:** Built using custom-painted navigation tabs (`AtmMenuButton`), flat action buttons (`FlatButton`), and `CardLayout` view switching.

## Tech Stack
* **Language:** Java
* **GUI Framework:** Java Swing & AWT (`Graphics2D`, `CardLayout`, Nimbus Look & Feel)

## How to Run
1. Ensure you have the Java Development Kit (JDK) installed.
2. Clone or download this repository.
3. Open a terminal in the root repository folder, compile, and run:
   ```bash
   javac Ber/ATMSystem.java
   java Ber.ATMSystem
   ```
