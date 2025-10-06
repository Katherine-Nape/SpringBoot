

import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    private final Queue<Transaction> transactions = new ConcurrentLinkedQueue<>();

    public TransactionService() {
    }

    public TransactionService() {
    }

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    public void clearTransactions() {
        transactions.clear();
    }

    public DoubleSummaryStatistics getStatistics() {
        OffsetDateTime now = OffsetDateTime.now();

        // Remover transações mais antigas que 60 segundos para não acumular
        transactions.removeIf(t -> t.getDataHora().isBefore(now.minusSeconds(60)));

        // Retornar estatísticas das que sobraram
        return transactions.stream()
                .mapToDouble(Transaction::getValor)
                .summaryStatistics();
    }

    public Queue<Transaction> getTransactions() {
        return transactions;
    }
}
