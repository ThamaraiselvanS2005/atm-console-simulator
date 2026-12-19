"""Compile the examples and check their console output using only standard tools."""
from pathlib import Path
from subprocess import run
from tempfile import TemporaryDirectory

# Main class, standard input, expected output
CASES = [('ATMInterface', '2\n0.10\n3\n0.09\n4\n1\n5\n0', 'Transfer 1.00 | balance 9999.01'),
 ('ATMInterface', '3\n10001\n0', 'Insufficient balance.'),
 ('ATMInterface', '2\n10001\n0', 'Deposit limit is 10000.00.'),
 ('ATMInterface', '4\n50001\n0', 'Transfer limit is 50000.00.'),
 ('ATMInterface', '3\n0\n0', 'Amount must be greater than zero.'),
 ('ATMInterface', '2\n-5\n3\n-5\n4\n-5\n5\n0', 'No transactions yet.'),
 ('ATMInterface', '2\n1.123\n1\n0', 'Balance 10000.00'),
 ('ATMInterface', '2', 'Deposit amount'),
 ('ATMInterface', '2\nabc\n0', 'Enter a positive amount with up to two decimal places.')]

CASES += [
    ("ATMInterface", "3\n10000\n3\n0.01\n5\n0", "Withdraw 10000.00 | balance 0.00"),
    ("ATMInterface", "2\n10000\n1\n0", "Balance 20000.00"),
    ("ATMInterface", "9\n0", "Choose a number from 0 to 5."),
    ("ATMInterface", "2\n12.50\n3\n2.50\n5\n0",
     "Deposit 12.50 | balance 10012.50\nWithdraw 2.50 | balance 10010.00"),
]

with TemporaryDirectory() as out:
    sources = sorted(str(p) for p in Path(__file__).parent.rglob("*.java"))
    run(["javac", "-d", out, *sources], check=True, timeout=60)
    for main, data, expected in CASES:
        result = run(["java", "-cp", out, main], input=data, text=True,
                     capture_output=True, timeout=8, check=True)
        lines = [line.rstrip() for line in result.stdout.splitlines()]
        # Inspect the expected response lines, skipping the repeated menu.
        lines = [line for line in lines if not line.startswith("1 Balance |")][-len(expected.splitlines()):]
        actual = "\n".join(lines)
        if actual != expected:
            raise AssertionError(f"{main} input {data!r}: expected {expected!r}, got {actual!r}")
    print(f"Compiled {len(sources)} files. Passed {len(CASES)} console checks.")
