package model.pessoa;

import model.comum.Endereco;

import java.time.LocalDate;

public class Gerente extends Pessoa {

    private String matricula;


    public Gerente(String nome, String cpf, LocalDate dataNascimento, Endereco endereco, String matricula) {
        super(nome, cpf, dataNascimento, endereco);
        this.matricula = matricula;
    }


    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
}
