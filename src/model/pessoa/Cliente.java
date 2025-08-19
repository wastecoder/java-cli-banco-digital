package model.pessoa;

import model.comum.Endereco;

import java.time.LocalDate;

public class Cliente extends Pessoa {

    public Cliente(String nome, String cpf, LocalDate dataNascimento, Endereco endereco) {
        super(nome, cpf, dataNascimento, endereco);
    }
}
