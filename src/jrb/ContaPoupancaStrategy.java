package jrb;

public class ContaPoupancaStrategy implements TaxStrategy {

    @Override
    public void aplicarTaxa(double saldo) {

        double rendimento = saldo * 0.01;

        System.out.println("Conta Poupança");
        System.out.println("Rendimento mensal: R$ " + rendimento);

    }
}