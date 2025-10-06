package java.API.Codando.springboot.dto;

public class Transactionr {
    private double valor;

    public Transaction() {
    }

    public Transaction(double valor) {
        this.valor = valor;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }
}