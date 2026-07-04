# Newspaper Agency Automation System

A robust, purely Object-Oriented Java (Swing) application engineered to fully automate the supply chain, subscription lifecycle, and financial operations of a high-volume newspaper agency.

## Technical Highlights

- **Pure Java OOP Architecture:** Built strictly using core Java principles (Encapsulation, Polymorphism, Collections) without relying on bloated external frameworks.
- **In-Memory Data Management:** Implements a dynamic, real-time `GlobalDatabase` utilizing generic `ArrayList` structures to handle continuous state changes for Customers, Publications, Subscriptions, Bills, and Delivery Personnel.
- **Algorithmic Route Generation:** Features an optimized sorting algorithm (`Collections.sort` with a custom `Comparator`) to dynamically generate and alphabetize daily delivery routes based on geographical zones.
- **Temporal Billing Logic:** Integrates Java's `LocalDate` API to accurately calculate monthly statements by programmatically handling subscription pauses (e.g., customer vacations) and dynamically tracking overdue account aging.

## System Documentation
This repository adheres to strict software engineering lifecycle standards. The official documentation can be found in the `docs/` directory:
- [Software Requirements Specification (SRS)](docs/SRS.pdf)
- [System Architecture (UML Diagrams)](docs/UML_Diagrams.pdf) 

## Core Modules

1. **Subscription & Customer Management:** Secure tracking of active accounts with the ability to temporarily suspend deliveries. Unpaid accounts trigger a staged delinquency pipeline (Polite Reminder $\rightarrow$ Auto-Cancellation).
2. **Automated Financials & Billing:** Dynamically computes accurate monthly statements accounting for dynamic per-copy pricing and paused days. Processes both Cash and Cheque transactions with automated receipt generation.
3. **Logistics & Delivery Commission:** Maps delivery personnel to regional nodes. Automatically calculates a 2.5% monthly commission dynamically derived from the cumulative value of publications delivered within their specific zone.

## Compilation & Execution

To run the application locally, ensure you have Java (JDK 8+) installed.

```bash
# Compile the source code
javac src/NewsAgencyApp.java

# Launch the Application
java -cp src NewsAgencyApp
```
