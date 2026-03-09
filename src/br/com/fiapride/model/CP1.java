package br.com.fiapride.model;

public class CP1 {

    private String tipo;
    private String placa;
    private double valor;

    public CP1(String tipo, String placa, double valor) {
        this.tipo = tipo;
        this.placa = placa;
        this.valor = valor;
    }

    public String getTipo() {
        return tipo;
    }

    public String getPlaca() {
        return placa;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }
}