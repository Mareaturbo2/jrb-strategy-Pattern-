package jrb;

public class ContaBancaria {

    private double saldo;
    private TaxStrategy strategy;

    public ContaBancaria(double saldo, TaxStrategy strategy) {

        this.saldo = saldo;
        this.strategy = strategy;

    }

    public void setStrategy(TaxStrategy strategy) {

        this.strategy = strategy;

    }

    public void calcularTaxa() {

        strategy.aplicarTaxa(saldo);

    }

}