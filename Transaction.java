import java.math.BigDecimal;
import java.time.Instant;

public class Transaction {

    private final BigDecimal amount;
    private final TransactionType transactionType;
    private final Instant timeStamp;

    public Transaction(BigDecimal amount, TransactionType transactionType, Instant timeStamp) {
        this.amount = amount;
        this.transactionType = transactionType;
        this.timeStamp = timeStamp;

    }

    public BigDecimal getAmount() {
        return amount;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public String getTimeStamp() {
        return timeStamp.toString();
    }
}
