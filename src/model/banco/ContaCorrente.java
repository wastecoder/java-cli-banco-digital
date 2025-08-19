package model.banco;

import model.pessoa.Cliente;

public class ContaCorrente extends Conta {

    private double taxaMensal;

    public void detalhesConta() {
        System.out.println("===============================");
        System.out.printf("Titular: %s%n", super.cliente.getNome());
        System.out.printf("Agencia: %d%n", super.agencia);
        System.out.printf("Numero: %d%n", super.numero);
        System.out.printf("Saldo: %.2f%n", super.saldo);
        System.out.printf("Data abertura: %s%n", super.dataAbertura);
        System.out.printf("Ativa: %s%n", super.ativa);
        System.out.println("-------------------------------");
        System.out.printf("Taxa mensal: %s%n", this.taxaMensal);
        System.out.println("===============================");
    }


    public ContaCorrente(int agencia, int numero, double saldo, double taxaMensal, Cliente cliente) {
        super(agencia, numero, saldo, cliente);
        this.taxaMensal = taxaMensal;
    }


    public double getTaxaMensal() {
        return taxaMensal;
    }

    public void setTaxaMensal(double taxaMensal) {
        this.taxaMensal = taxaMensal;
    }
}
