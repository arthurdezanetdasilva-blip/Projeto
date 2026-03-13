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
public class Medico extends Pessoa {

    private String especialidade;

    public Medico(String nome, int idade, String cpf, String especialidade) {
        super(nome, idade, cpf);
        this.especialidade = especialidade;
    }

    @Override
    public void exibirDados() {
        System.out.println("MEDICO");
        super.exibirDados();
        System.out.println("Especialidade: " + especialidade);
        System.out.println("----------------------");
    }
}