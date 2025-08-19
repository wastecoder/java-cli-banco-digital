package model.banco;

import model.pessoa.Cliente;

public class ContaPoupanca extends Conta {

    private double taxaRendimento;

    public void detalhesConta() {
        System.out.println("===============================");
        System.out.printf("Titular: %s%n", super.cliente.getNome());
        System.out.printf("Agencia: %d%n", super.agencia);
        System.out.printf("Numero: %d%n", super.numero);
        System.out.printf("Saldo: %.2f%n", super.saldo);
        System.out.printf("Data abertura: %s%n", super.dataAbertura);
        System.out.printf("Ativa: %s%n", super.ativa);
        System.out.println("-------------------------------");
        System.out.printf("Taxa rendimento: %s%n", this.taxaRendimento);
        System.out.println("===============================");
    }


    public ContaPoupanca(int agencia, int numero, double saldo, double taxaRendimento, Cliente cliente) {
        super(agencia, numero, saldo, cliente);
        this.taxaRendimento = taxaRendimento;
    }


    public double getTaxaRendimento() {
        return taxaRendimento;
    }

    public void setTaxaRendimento(double taxaRendimento) {
        this.taxaRendimento = taxaRendimento;
    }
}
