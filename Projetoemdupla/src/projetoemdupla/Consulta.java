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
public class Consulta {

    private Paciente paciente;
    private Medico medico;
    private String data;
    public Consulta(Paciente paciente, Medico medico, String data) {
        this.paciente = paciente;
        this.medico = medico;
        this.data = data;
    }

    public void exibirConsulta() {
        System.out.println("Consulta marcada");
        System.out.println("Paciente: " + paciente.nome);
        System.out.println("Medico: " + medico.nome);
        System.out.println("Data: " + data);
        System.out.println("----------------------");
    }
}