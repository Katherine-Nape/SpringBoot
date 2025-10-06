package API.Codando.springboot.service;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

import org.springframework.boot.autoconfigure.pulsar.PulsarProperties.Transaction;

public class TransactionService {
    private final Queue<Transaction> transactions = new ConcurrentLinkedQueue<>();
    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }
    public void clearTransactions() {
        transactions.clear();
    }
    public DoubleSummaryStatistics getStatistics() {
        return transactions.stream()
                .mapToDouble(Transaction::getValor)
                .summaryStatistics();
    }


}