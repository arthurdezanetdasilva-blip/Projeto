/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package projetoemdupla;

/**
 *
 * @author aluno.saolucas
 */
public class Paciente extends Pessoa {

    private String historico;

    public Paciente(String nome, int idade, String cpf, String historico) {
        super(nome, idade, cpf);
        this.historico = historico;
    }

    @Override
    public void exibirDados() {
        System.out.println("PACIENTE");
        super.exibirDados();
        System.out.println("Histórico: " + historico);
        System.out.println("----------------------");
    }
}