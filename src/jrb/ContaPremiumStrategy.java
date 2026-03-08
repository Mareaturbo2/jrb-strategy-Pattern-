package jrb;

public class ContaPremiumStrategy implements TaxStrategy {

    @Override
    public void aplicarTaxa(double saldo) {

        System.out.println("Conta Premium");
        System.out.println("Nenhuma taxa aplicada.");

    }
}