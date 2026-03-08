package jrb;

public class Main {

    public static void main(String[] args) {

        ContaBancaria conta = new ContaBancaria(1000, new ContaCorrenteStrategy());

        conta.calcularTaxa();

        System.out.println();

        conta.setStrategy(new ContaPoupancaStrategy());
        conta.calcularTaxa();

        System.out.println();

        conta.setStrategy(new ContaPremiumStrategy());
        conta.calcularTaxa();

    }
}