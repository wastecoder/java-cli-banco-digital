package interfaces;

import model.banco.Conta;

public interface IContaService {
    void sacar(Conta conta, double valor);
    void depositar(Conta conta, double valor);
    void transferir(Conta origem, Conta destino, double valor);
    void imprimirExtrato(Conta conta);
    void detalhesConta(Conta conta);
}
