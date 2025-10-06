package API.Codando.springboot.service;

import java.util.Queue;

public class TransactionService {
    private final Queue<Transaction> transactions = new java.util.concurrent.ConcurrentLinkedQueue<>();



}