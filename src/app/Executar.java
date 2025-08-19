package app;

import interfaces.IBancoService;
import interfaces.IContaService;
import model.banco.Banco;
import model.banco.Conta;
import model.banco.ContaCorrente;
import model.banco.ContaPoupanca;
import model.comum.Endereco;
import model.pessoa.Cliente;
import model.pessoa.Gerente;
import service.BancoService;
import service.ContaService;

import java.time.LocalDate;

public class Executar {

    public static void main(String[] args) {
        // ==== SERVICES ====
        IBancoService bancoService = new BancoService();
        IContaService contaService = new ContaService();


        // ==== BANCO ====
        Gerente gerente = new Gerente(
                "Carlos Silva",
                "12345678901",
                LocalDate.of(1980, 5, 10),
                new Endereco("Rua das Flores", "50", "SP", "São Paulo", "01010-000"),
                "112233"
        );
        Banco banco = new Banco(
                "Banco Digital Dio",
                "12.345.678/0001-99",
                "(11) 99999-9999",
                new Endereco("Av. Paulista", "1000", "SP", "São Paulo", "01310-100"),
                gerente
        );


        // ==== CLIENTES ====
        Cliente cliente1 = new Cliente(
                "João Souza",
                "11111111111",
                LocalDate.of(1990, 3, 15),
                new Endereco("Av. Brasil", "123", "RJ", "Rio de Janeiro", "22220-000")
        );
        Cliente cliente2 = new Cliente(
                "Maria Oliveira",
                "22222222222",
                LocalDate.of(1995, 8, 20),
                new Endereco("Rua Central", "456", "MG", "Belo Horizonte", "30110-000")
        );

        bancoService.adicionarCliente(banco, cliente1);
        bancoService.adicionarCliente(banco, cliente2);


        // ==== CONTAS ====
        Conta conta1 = new ContaCorrente(1, 1001, 0, 12.90, cliente1);

        Conta conta2 = new ContaPoupanca(1, 2001, 0, 0.05, cliente2);

        bancoService.adicionarConta(banco, conta1);
        bancoService.adicionarConta(banco, conta2);

        contaService.detalhesConta(conta1);
        contaService.detalhesConta(conta2);


        // ==== OPERAÇÕES ====
        System.out.println("\n>> João depositando R$1000");
        contaService.depositar(conta1, 1000);

        System.out.println(">> Maria depositando R$500");
        contaService.depositar(conta2, 500);

        System.out.println(">> João sacando R$200");
        contaService.sacar(conta1, 200);

        System.out.println(">> João transfere R$300 para Maria");
        contaService.transferir(conta1, conta2, 300);


        // ==== EXTRATOS ====
        System.out.println("\n|------- Extrato João -------|");
        contaService.imprimirExtrato(conta1);

        System.out.println("\n|------- Extrato Maria -------|");
        contaService.imprimirExtrato(conta2);


        // ==== LISTAGEM BANCO ====
        System.out.println("\n|------- Clientes do Banco -------|");
        bancoService.listarClientes(banco)
                .forEach(c -> System.out.println(c.getNome() + " - CPF: " + c.getCpf()));

        System.out.println("\n|------- Contas do Banco -------|");
        bancoService.listarContas(banco)
                .forEach(c -> System.out.println("Conta: " + c.getNumero() + " | Cliente: " + c.getCliente().getNome()));
    }
}
