package java.API.Codando.springboot.dto;

public class TransactionRequest {
    private double valor;

    public TransactionRequest() {
    }

    public TransactionRequest(double valor) {
        this.valor = valor;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }
}