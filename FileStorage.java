import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class FileStorage {

    public void saveAccounts(List<Account> accounts, String path) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {

            for (Account account : accounts) {
                String cleanName = account.getHolderName().replace(",", "");
                String line = String.join(",", account.getAccountNumber(), cleanName,
                        account.getAccountType().toString(), account.getBalance().toString());

                writer.write(line);
                writer.newLine();
            }

        } catch (IOException e) {
            System.err.println("Error saving accounts" + e);

        }

    }

    public List<Account> loadAccounts(String path) {
        List<Account> accounts = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line=reader.readLine()) != null) {

                if (line.isBlank()) {
                    continue;
                }
                try {
                    String[] parts = line.split(",", -1);
                    if (parts.length != 4) {
                        System.err.println("Skipping malformed line: " + line);
                        continue;
                    }
                    String accountNumber = parts[0].trim();
                    String holderName = parts[1].trim();
                    AccountType type = AccountType.valueOf(parts[2]);
                    BigDecimal balance = new BigDecimal(parts[3]);

                    accounts.add(new Account(accountNumber, holderName, type, balance));
                } catch (IllegalArgumentException e) {
                    System.err.println("Skipping invalid account data (" + line + "): " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.err.println("Failed to read accounts from " + path + ": " + e.getMessage());
        }
        return accounts;
    }

}
