package jrb;

public class ContaCorrenteStrategy implements TaxStrategy {

    @Override
    public void aplicarTaxa(double saldo) {

        double taxa = saldo * 0.02;

        System.out.println("Conta Corrente");
        System.out.println("Taxa de manutenção: R$ " + taxa);

    }
}