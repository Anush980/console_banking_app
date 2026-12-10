import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Bank {
    List<Account> accounts = new ArrayList<>();

    public Account openAccount(String holderName, AccountType accountType) {
        String accountNumber = accountNumberGenerator();
        if (holderName == null || holderName.trim().isEmpty()) {
            throw new IllegalArgumentException("Holder name cannot be empty");
        }
        Account account = new Account(accountNumber, holderName, accountType, BigDecimal.ZERO);
        accounts.add(account);
        return account;
    }

    public Account findAccount(String accountNumber) {

        Account account = accounts.stream()
                .filter(acc -> acc.getAccountNumber().equals(accountNumber))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Account not found: " + accountNumber));

        return account;
    }

    public void addAccount(Account account) {
        if (account == null) {
            throw new IllegalArgumentException("Account cannot be null");
        }
        accounts.add(account);
    }

    public List<Account> listAccounts() {
        return accounts;
    }

    public void transferFunds(String fromAccountNumber, String toAccountNumber, BigDecimal amount) {
        if (fromAccountNumber == null || toAccountNumber == null) {
            throw new IllegalArgumentException("Account numbers cannot be null");
        }
        if (fromAccountNumber.equals(toAccountNumber)) {
            throw new IllegalArgumentException("You can't transfer to your own account");
        }

        Account fromAccount = findAccount(fromAccountNumber);
        Account toAccount = findAccount(toAccountNumber);

        fromAccount.withdraw(amount);
        toAccount.deposit(amount);
    }

    private String accountNumberGenerator() {
        return UUID.randomUUID().toString();
    }
}