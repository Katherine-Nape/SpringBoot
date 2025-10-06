package API.Codando.springboot.dto;

import java.time.OffsetDateTime;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class TransactionRequest {

    @NotNull
    @Min
    private double valor;
    private OffsetDateTime dataHora;




}
