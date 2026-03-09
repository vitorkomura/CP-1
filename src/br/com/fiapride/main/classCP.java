package br.com.fiapride.main;

import br.com.fiapride.model.CP1;

public class classCP {

    public static void main(String[] args) {

        CP1 veiculo1 = new CP1("Carro", "ABC-1234", 50000);

        System.out.println("Tipo: " + veiculo1.getTipo());
        System.out.println("Placa: " + veiculo1.getPlaca());
        System.out.println("Valor: " + veiculo1.getValor());

        veiculo1.setValor(45000);

        System.out.println("Novo valor do veículo: " + veiculo1.getValor());
    }
}