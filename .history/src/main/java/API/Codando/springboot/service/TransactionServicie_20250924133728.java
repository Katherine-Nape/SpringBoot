package API.Codando.springboot.service;

import org.springframework.stereotype.Service;

@Service
public class TransactionServicie {
    private final Queue<Transaction> transactions = new ConcurrentLinkedQueue<>();
    
    public
}