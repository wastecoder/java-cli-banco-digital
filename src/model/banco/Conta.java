package model.banco;


import model.pessoa.Cliente;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class Conta {

    protected int agencia;
    protected int numero;
    protected double saldo;
    protected boolean ativa;
    protected LocalDate dataAbertura;

    protected Cliente cliente;
    protected List<Transacao> historico;


    protected Conta(int agencia, int numero, double saldo, Cliente cliente) {
        this.agencia = agencia;
        this.numero = numero;
        this.saldo = saldo;
        this.ativa = true;
        this.dataAbertura = LocalDate.now();
        this.cliente = cliente;
        this.historico = new ArrayList<>();
    }


    public int getAgencia() {
        return agencia;
    }

    public void setAgencia(int agencia) {
        this.agencia = agencia;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public LocalDate getDataAbertura() {
        return dataAbertura;
    }

    public void setDataAbertura(LocalDate dataAbertura) {
        this.dataAbertura = dataAbertura;
    }

    public boolean isAtiva() {
        return ativa;
    }

    public void setAtiva(boolean ativa) {
        this.ativa = ativa;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public List<Transacao> getHistorico() {
        return historico;
    }

    public void setHistorico(List<Transacao> historico) {
        this.historico = historico;
    }
}
