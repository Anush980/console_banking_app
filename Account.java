
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

class Account {
    private final String accountNumber;
    private final String holderName;
    private AccountType accountType;
    private BigDecimal balance;
    private BigDecimal maxTransactionAmount = BigDecimal.valueOf(50000);
    private BigDecimal minimunSavingBalance = BigDecimal.valueOf(200);
    List<Transaction> transactions = new ArrayList<>();

    public Account(String accountNumber, String holderName, AccountType accountType, BigDecimal balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.accountType = accountType;
        this.balance = balance.setScale(2, RoundingMode.HALF_UP);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public String getHolderName() {
        return holderName;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void deposit(BigDecimal amount) {
        validateTransactionAmount(amount);

        balance = balance.add(amount).setScale(2, RoundingMode.HALF_UP);
        transactions.add(new Transaction(amount, TransactionType.DEPOSIT, Instant.now()));
    }

    public void withdraw(BigDecimal amount) {
        validateTransactionAmount(amount);
        if (balance.compareTo(amount) < 0) {
            throw new IllegalArgumentException("Insufficient balance");
        }
        BigDecimal remainingBalance = balance.subtract(amount).setScale(2, RoundingMode.HALF_UP);
        if (accountType == AccountType.SAVINGS && remainingBalance.compareTo(minimunSavingBalance) < 0) {
            throw new IllegalArgumentException(
                    "SAVINGS accounts must keep a minimum balance of " + minimunSavingBalance);
        }
        balance = remainingBalance;
        transactions.add(new Transaction(amount, TransactionType.WITHDRAWAL, Instant.now()));
    }

    public List<Transaction> printStatement() {
        return transactions.reversed();
    }

    private void validateTransactionAmount(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        if (amount.compareTo(maxTransactionAmount) > 0) {
            throw new IllegalArgumentException(
                    "You can't deposit or withdraw money larger than " + maxTransactionAmount);
        }
    }
}