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
public class Recepcionista extends Pessoa {

    private String turno;

    public Recepcionista(String nome, int idade, String cpf, String turno) {
        super(nome, idade, cpf);
        this.turno = turno;
    }

    @Override
    public void exibirDados() {
        System.out.println("RECEPCIONISTA");
        super.exibirDados();
        System.out.println("Turno: " + turno);
        System.out.println("----------------------");
    }
}