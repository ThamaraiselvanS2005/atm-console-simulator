import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/** Single-session simulator. All balances and transactions are fictional. */
public class ATMInterface {
    private BigDecimal balance = new BigDecimal("10000.00");
    private final List<String> history = new ArrayList<>();

    private void transact(String action, String input) {
        if (!input.matches("[0-9]{1,12}(\\.[0-9]{1,2})?")) {
            System.out.println("Enter a positive amount with up to two decimal places.");
            return;
        }
        BigDecimal amount = new BigDecimal(input).setScale(2);
        boolean deposit = action.equals("Deposit");
        if (amount.signum() <= 0) {
            System.out.println("Amount must be greater than zero.");
        } else if (deposit && amount.compareTo(BigDecimal.valueOf(10000)) > 0) {
            System.out.println("Deposit limit is 10000.00.");
        } else if (action.equals("Transfer") && amount.compareTo(BigDecimal.valueOf(50000)) > 0) {
            System.out.println("Transfer limit is 50000.00.");
        } else if (!deposit && amount.compareTo(balance) > 0) {
            System.out.println("Insufficient balance.");
        } else {
            balance = deposit ? balance.add(amount) : balance.subtract(amount);
            history.add(action + " " + amount + " | balance " + balance);
            System.out.println("Balance " + balance);
        }
    }

    private void run(Scanner input) {
        System.out.println("Demo account | Balance " + balance);
        while (true) {
            System.out.println("1 Balance | 2 Deposit | 3 Withdraw | 4 Transfer | 5 History | 0 Exit");
            if (!input.hasNextLine()) return;
            String choice = input.nextLine().trim();
            switch (choice) {
                case "0" -> { return; }
                case "1" -> System.out.println("Balance " + balance);
                case "2", "3", "4" -> {
                    String action = switch (choice) {
                        case "2" -> "Deposit";
                        case "3" -> "Withdraw";
                        default -> "Transfer";
                    };
                    System.out.println(action + " amount");
                    if (!input.hasNextLine()) return;
                    transact(action, input.nextLine().trim());
                }
                case "5" -> {
                    if (history.isEmpty()) System.out.println("No transactions yet.");
                    history.forEach(System.out::println);
                }
                default -> System.out.println("Choose a number from 0 to 5.");
            }
        }
    }

    public static void main(String[] args) {
        new ATMInterface().run(new Scanner(System.in));
    }
}
