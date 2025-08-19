package model.banco;

import model.pessoa.Cliente;
import model.comum.Endereco;
import model.pessoa.Gerente;

import java.util.ArrayList;
import java.util.List;

public class Banco {

    private String nome;
    private String cnpj;
    private String telefone;

    private Endereco endereco;
    private Gerente gerente;
    private List<Conta> contas;
    private List<Cliente> clientes;

    public Banco(String nome, String cnpj, String telefone, Endereco endereco, Gerente gerente) {
        this.nome = nome;
        this.cnpj = cnpj;
        this.telefone = telefone;
        this.endereco = endereco;
        this.gerente = gerente;
        this.contas = new ArrayList<>();
        this.clientes = new ArrayList<>();
    }


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public Gerente getGerente() {
        return gerente;
    }

    public void setGerente(Gerente gerente) {
        this.gerente = gerente;
    }

    public List<Conta> getContas() {
        return contas;
    }

    public void setContas(List<Conta> contas) {
        this.contas = contas;
    }

    public List<Cliente> getClientes() {
        return clientes;
    }

    public void setClientes(List<Cliente> clientes) {
        this.clientes = clientes;
    }
}
