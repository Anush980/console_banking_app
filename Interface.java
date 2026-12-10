import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class Interface {

     private static final String FILE_PATH = "accounts.txt";
    public static void main(String[] args) {
        FileStorage file = new FileStorage();
       
        Bank bank = new Bank();
        Scanner sc = new Scanner(System.in);

        List<Account> loadedAccounts = file.loadAccounts(FILE_PATH);

        for (Account acc : loadedAccounts) {
            bank.addAccount(acc);
        }
        System.out.println("Loaded " + loadedAccounts.size());

        while (true) {
            System.out.println("Welcome to the Bank Application!");
            System.out.println("Please select an option:");
            System.out.println("1. Open a new account");
            System.out.println("2. Deposit money");
            System.out.println("3. Withdraw money");
            System.out.println("4. Transfer money");
            System.out.println("5. List accounts");
            System.out.println("6. Statement");
            System.out.println("7. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: {
                    System.out.println("Enter the account holder's name:");
                    String holderName = sc.nextLine().trim();

                    System.out.println("Select account type:");
                    System.out.println("1. SAVINGS");
                    System.out.println("2. CURRENT");
                    String typeChoice = sc.nextLine().trim();

                    AccountType selectedType;
                    if (typeChoice.equals("1")) {
                        selectedType = AccountType.SAVINGS;
                    } else if (typeChoice.equals("2")) {
                        selectedType = AccountType.CURRENT;
                    } else {
                        System.out.println("Invalid account type. Account not created.");
                        break;
                    }

                    Account created = bank.openAccount(holderName, selectedType);
                    System.out.println(
                            "Account opened successfully! Type: " + created.getAccountType()
                                    + ", Account Number: " + created.getAccountNumber());
                    break;
                }
                case 2: {
                    System.out.println("Enter the account number:");
                    String accountNumber = sc.nextLine().trim();
                    System.out.println("Enter the amount to deposit:");
                    BigDecimal depositAmount = new BigDecimal(sc.nextLine().trim());

                    Account account = bank.findAccount(accountNumber);
                    if (account != null) {
                        try {
                            account.deposit(depositAmount);
                            System.out.println("Deposit successful! New balance: " + account.getBalance());
                        } catch (IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        }
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;
                }
                case 3: {
                    System.out.println("Enter the account number:");
                    String accountNumber = sc.nextLine().trim();
                    System.out.println("Enter the amount to withdraw:");
                    BigDecimal withdrawAmount = new BigDecimal(sc.nextLine().trim());

                    Account account = bank.findAccount(accountNumber);
                    if (account != null) {
                        try {
                            account.withdraw(withdrawAmount);
                            System.out.println("Withdrawal successful! New balance: " + account.getBalance());
                        } catch (IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        }
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;
                }
                case 4: {
                    System.out.println("Enter the account number you want to transfer money FROM : ");
                    String fromAccountNumber = sc.nextLine().trim();

                    System.out.println("Enter the account number you want to transfer money TO : ");
                    String toAccountNumber = sc.nextLine().trim();

                    System.out.println("Enter the amount you want to transfer : ");
                    BigDecimal amount = new BigDecimal(sc.nextLine().trim());

                    try {
                        bank.transferFunds(fromAccountNumber, toAccountNumber, amount);
                        System.out.println("Transfer Successful!");

                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                }
                case 5: {
                    List<Account> accounts = bank.listAccounts();
                    if (accounts.isEmpty()) {
                        System.out.println("No accounts found!");
                    } else {
                        for (Account acc : accounts) {
                            System.out.println(
                                    "Account Number: " + acc.getAccountNumber()
                                            + ", Holder Name: " + acc.getHolderName()
                                            + ", Balance: " + acc.getBalance());
                        }
                    }
                    break;
                }
                case 6: {
                    System.out.println("Enter the account number");
                    String accountNumber = sc.nextLine().trim();
                    Account account = bank.findAccount(accountNumber);
                    List<Transaction> transactions = account.printStatement();
                    for (Transaction tsx : transactions) {
                        System.out.println("Transaction Type: " + tsx.getTransactionType() + ", Amount: "
                                + tsx.getAmount() + ", TimeStamp: " + tsx.getTimeStamp());
                    }
                    break;
                }

                case 7:
                    file.saveAccounts(bank.listAccounts(), FILE_PATH);
                    System.out.println("Accounts saved to " + FILE_PATH + ". Exiting the application. Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid option selected. Please try again.");
            }
        }
    }
}