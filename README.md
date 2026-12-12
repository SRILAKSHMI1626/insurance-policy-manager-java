# Insurance Policy Registration & Status Management System

A menu-driven Java console application that automates customer insurance policy enrollment, controlled updates, and summary reporting using Object-Oriented Programming (OOP) principles.

## Features
- **Flexible Policy Registration:** Supports creating policy records with default initial status (`Pending`, `0.0` approved amount) or complete policy details using overloaded constructors.
- **Update Approved Amount:** Safely updates the approved claim/policy amount after validating that it falls between `0` and the total `policyAmount`.
- **Change Policy Status:** Updates the policy approval status while rejecting empty or whitespace-only inputs.
- **View Policy Summary:** Displays complete customer and policy details including policy amount, approved amount, and current status.

## OOP Concepts Used
- **Constructor Overloading:** `InsurancePolicy` defines multiple constructors with different parameter lists to support flexible object initialization.
- **Encapsulation (`private`):** Protects sensitive policy fields (`customerName`, `policyType`, `policyAmount`, `approvedAmount`, `policyStatus`) and allows updates only through validated methods.
- **Input Validation:** Ensures policy amounts are positive, approved amounts never exceed the policy limit, and non-numeric menu entries are handled safely.

## Project Structure
```text
insurance-policy-manager-java/
└── InsuranceDemo.java
```

## How to Run
1. **Clone the repository:**
   ```bash
   git clone [https://github.com/SRILAKSHMI1626/insurance-policy-manager-java.git](https://github.com/SRILAKSHMI1626/insurance-policy-manager-java.git)
   cd insurance-policy-manager-java
   ```
2. **Compile and run:**
   ```bash
   javac -d . InsuranceDemo.java
   java InsuranceDemo.InsuranceDemo
   ```

## Sample Input & Output
```text
Enter Customer Name: Kavitha
Enter Policy Type: Health Insurance
Enter Policy Amount: 150000
Policy Profile Created

--- Menu ---
1. Update Approved Amount
2. Change Policy Status
3. View Summary
4. Exit
Enter choice: 3

Policy Summary
Customer: Kavitha
Policy Type: Health Insurance
Policy Amount: 150000.0
Approved Amount: 0.0
Policy Status: Pending
```
