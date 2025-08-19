package interfaces;

import model.pessoa.Cliente;
import model.banco.Banco;
import model.banco.Conta;

import java.util.List;

public interface IBancoService {
    void adicionarConta(Banco banco, Conta conta);
    void removerConta(Banco banco, Conta conta);
    List<Conta> listarContas(Banco banco);

    void adicionarCliente(Banco banco, Cliente cliente);
    List<Cliente> listarClientes(Banco banco);

    Conta buscarContaPorNumero(Banco banco, int numero);
    Cliente buscarClientePorCpf(Banco banco, String cpf);
}
