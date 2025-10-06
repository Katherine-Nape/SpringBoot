package API.Codando.springboot.controller;

import java.time.OffsetDateTime;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import API.Codando.springboot.dto.TransactionRequest;
import API.Codando.springboot.service.TransactionService;

@RestController
@RequestMapping("/transacao")
public class TransactionController {
    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService){
        this.transactionService = transactionService;
    }
    @PostMapping
    public ResponseEntity<Void> createTransaction(@Valid @RequestBody TransactionRequest request){
        if (request.dataHora().isAfter(OffsetDateTime.now())) {
            // handle future date case, e.g., return bad request
            return ResponseEntity.badRequest().build();
        }
        // Call your service to process the transaction here
        transactionService.processTransaction(request);
        return ResponseEntity.ok().build();
    }

}
