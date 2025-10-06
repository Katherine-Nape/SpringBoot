package API.Codando.springboot.dto;

import java.time.OffsetDateTime;

import jakarta.validation.constraints.NotNull;

public class TransactionRequest {

    @NotNull
    private double valor;
    private OffsetDateTime dataHora;




}
