import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;



public class Bank {
    List<Account> accounts = new ArrayList<>();

    public Account openAccount(String holderName,AccountType accountType) {
        String accountNumber = accountNumberGenerator();
        if(holderName == null || holderName.trim().isEmpty()){
            throw new IllegalArgumentException("Holder name cannot be empty");
        }
        Account account = new Account(accountNumber, holderName,accountType, BigDecimal.ZERO);
        accounts.add(account);
        return account;
    }

    public Account findAccount(String accountNumber) {
        for (Account account : accounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }
        return null;
    }

    public List<Account> listAccounts() {
        return accounts;
    }

    private String accountNumberGenerator() {
        return UUID.randomUUID().toString();
    }
}