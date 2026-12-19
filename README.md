# ATM console simulator

A college Java project revisited as a session-only exercise in input validation and decimal arithmetic. All funds are fictional. The simulator never needs personal details or credentials.

## Try a transaction

Run `java ATMInterface.java` from the repository root with JDK 21. Enter each choice and amount on a separate line.

| Input | Result |
| --- | --- |
| 2 then 25.50 | Deposit into the starting balance of 10000.00 |
| 3 then 10 | Withdraw, leaving 10015.50 |
| 4 then 15.50 | Simulate an outgoing transfer, leaving 10000.00 |
| 5 | Review the three successful entries in order |
| 1 | Show the current balance |
| 0 | Exit and discard the session |

Amounts must be positive, with up to two decimal places. Each deposit is limited to 10000 and each transfer to 50000. Withdrawals and transfers cannot exceed the balance. A transfer only debits the demo account. There is no network connection, recipient or persistent storage.

## Original submission

The [original Java source](archive/ATMInterface.java.txt) and [sample output](Output%20of%20%20ATM%20Interface%20Project.pdf) document the college version. The [revised program](ATMInterface.java) removes the pretend login, uses exact decimal arithmetic and handles interrupted input.

## What happens if a withdrawal fails?

Try withdrawing 10000, then another 0.01. The first request uses the entire balance. The second shows an error and leaves the balance at 0.00. Choose 5 to confirm that only the first withdrawal appears in the history.

The program checks the amount and available funds before it changes the balance. Successful transactions record the resulting balance so earlier entries remain easy to verify.

## Automated checks

Run `python3 check.py` with Python 3.9+ and JDK 21 on your PATH. The script compiles all Java sources in a temporary directory and compares selected console runs with expected results. GitHub Actions runs the same checks on pushes and pull requests.

The later revisions, documentation and checks were prepared with AI assistance.
