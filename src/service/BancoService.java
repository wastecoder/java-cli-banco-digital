package service;

import interfaces.IBancoService;
import model.banco.Banco;
import model.banco.Conta;
import model.pessoa.Cliente;

import java.util.List;
import java.util.Optional;

public class BancoService implements IBancoService {

    @Override
    public void adicionarConta(Banco banco, Conta conta) {
        banco.getContas().add(conta);
    }

    @Override
    public void removerConta(Banco banco, Conta conta) {
        banco.getContas().remove(conta);
    }

    @Override
    public List<Conta> listarContas(Banco banco) {
        return banco.getContas();
    }

    @Override
    public void adicionarCliente(Banco banco, Cliente cliente) {
        banco.getClientes().add(cliente);
    }

    @Override
    public List<Cliente> listarClientes(Banco banco) {
        return banco.getClientes();
    }

    @Override
    public Conta buscarContaPorNumero(Banco banco, int numero) {
        if (banco.getContas() == null) return null;

        Optional<Conta> conta = banco.getContas()
                .stream()
                .filter(c -> c.getNumero() == numero)
                .findFirst();

        return conta.orElse(null);
    }

    @Override
    public Cliente buscarClientePorCpf(Banco banco, String cpf) {
        if (banco.getClientes() == null) return null;

        Optional<Cliente> cliente = banco.getClientes()
                .stream()
                .filter(c -> c.getCpf().equals(cpf))
                .findFirst();

        return cliente.orElse(null);
    }
}
