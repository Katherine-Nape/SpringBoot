package API.Codando.springboot.service;

import org.springframework.stereotype.Service;

@Service
public class TransactionServicie {
    private final Queue<Transaction> transactions = new ConcurrentLinkedQueue<>();
    
    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }
    public void clearTransactions() {
        transactions.clear();
    }
    public DoubleSummaryStatistics getStatistics() {
        OFF
        return transactions.stream()
                .mapToDouble(Transaction::getValor)
                .summaryStatistics();
    }
}