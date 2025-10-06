package API.Codando.springboot.dto;

import java.time.OffsetDateTime;

import jakarta.validation.constraints.NotNull;

public class TransactionRequest {

    @NotNull
    @min
    private double valor;
    private OffsetDateTime dataHora;




}
