package model.banco;

import model.comum.TransacaoTipo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transacao {

    private LocalDateTime dataHora;
    private TransacaoTipo tipo;
    private double valor;
    private Conta origem;
    private Conta destino;


    public Transacao(LocalDateTime dataHora, TransacaoTipo tipo, double valor, Conta origem, Conta destino) {
        this.dataHora = dataHora;
        this.tipo = tipo;
        this.valor = valor;
        this.origem = origem;
        this.destino = destino;
    }


    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public TransacaoTipo getTipo() {
        return tipo;
    }

    public void setTipo(TransacaoTipo tipo) {
        this.tipo = tipo;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public Conta getOrigem() {
        return origem;
    }

    public void setOrigem(Conta origem) {
        this.origem = origem;
    }

    public Conta getDestino() {
        return destino;
    }

    public void setDestino(Conta destino) {
        this.destino = destino;
    }

    @Override
    public String toString() {
        String origemStr = (origem != null) ? String.valueOf(origem.getNumero()) : "-";
        String destinoStr = (destino != null) ? String.valueOf(destino.getNumero()) : "-";
        return String.format("[%s] %s de R$ %.2f | Origem: %s | Destino: %s",
                dataHora.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")),
                tipo,
                valor,
                origemStr,
                destinoStr
        );
    }
}
