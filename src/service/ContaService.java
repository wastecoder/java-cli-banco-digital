package service;

import interfaces.IContaService;
import model.banco.Conta;
import model.banco.Transacao;
import model.comum.TransacaoTipo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ContaService implements IContaService {

    @Override
    public void sacar(Conta conta, double valor) {
        if (valor <= 0 || valor > conta.getSaldo()) {
            System.out.println(">> Saque inválido!");
            return;
        }

        conta.setSaldo(conta.getSaldo() - valor);
        conta.getHistorico().add(new Transacao(
                LocalDateTime.now(),
                TransacaoTipo.SAQUE,
                valor,
                conta,
                null
        ));
    }

    @Override
    public void depositar(Conta conta, double valor) {
        if (valor <= 0) {
            System.out.println(">> Depósito inválido!");
            return;
        }

        conta.setSaldo(conta.getSaldo() + valor);
        conta.getHistorico().add(new Transacao(
                LocalDateTime.now(),
                TransacaoTipo.DEPOSITO,
                valor,
                null,
                conta
        ));
    }

    @Override
    public void transferir(Conta origem, Conta destino, double valor) {
        if (valor <= 0 || valor > origem.getSaldo()) {
            System.out.println(">> Transferência inválida!");
            return;
        }

        origem.setSaldo(origem.getSaldo() - valor);
        destino.setSaldo(destino.getSaldo() + valor);

        origem.getHistorico().add(new Transacao(
                LocalDateTime.now(),
                TransacaoTipo.TRANSFERENCIA,
                valor,
                origem,
                destino
        ));

        destino.getHistorico().add(new Transacao(
                LocalDateTime.now(),
                TransacaoTipo.TRANSFERENCIA,
                valor,
                origem,
                destino
        ));
    }

    @Override
    public void detalhesConta(Conta conta) {
        System.out.println("====== Detalhes da Conta ======");
        System.out.printf(">> Titular: %s%n", conta.getCliente().getNome());
        System.out.printf(">> Agência: %d%n", conta.getAgencia());
        System.out.printf(">> Número: %d%n", conta.getNumero());
        System.out.printf(">> Saldo atual: %.2f%n", conta.getSaldo());
        System.out.printf(">> Está ativa? %s%n", conta.isAtiva());
        System.out.printf(">> Data de cadastro: %s%n", conta.getDataAbertura().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        System.out.println("===============================");
    }

    @Override
    public void imprimirExtrato(Conta conta) {
        System.out.println("====== Extrato da Conta ======");
        System.out.printf(">> Titular: %s%n", conta.getCliente().getNome());
        System.out.printf(">> Saldo atual: %.2f%n", conta.getSaldo());
        System.out.println("--- Movimentações ---");
        conta.getHistorico().forEach(System.out::println);
        System.out.println("==============================");
    }
}
