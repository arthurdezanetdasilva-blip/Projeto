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
import java.util.ArrayList;
import java.util.Scanner;

public class projetoemdupla{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Pessoa> pessoas = new ArrayList<>();
        ArrayList<Paciente> pacientes = new ArrayList<>();
        ArrayList<Medico> medicos = new ArrayList<>();
        ArrayList<Consulta> consultas = new ArrayList<>();

        int opcao;

        do {

            System.out.println("\n===== CLINICA MEDICA =====");
            System.out.println("1 - Cadastrar paciente");
            System.out.println("2 - Cadastrar medico");
            System.out.println("3 - Agendar consulta");
            System.out.println("4 - Listar consultas");
            System.out.println("5 - Exibir pessoas cadastradas");
            System.out.println("6 - Sair");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:

                    System.out.print("Nome: ");
                    String nomeP = sc.nextLine();

                    System.out.print("Idade: ");
                    int idadeP = sc.nextInt();
                    sc.nextLine();

                    System.out.print("CPF: ");
                    String cpfP = sc.nextLine();

                    System.out.print("Historico medico: ");
                    String hist = sc.nextLine();

                    Paciente paciente = new Paciente(nomeP, idadeP, cpfP, hist);

                    pacientes.add(paciente);
                    pessoas.add(paciente);

                    System.out.println("Paciente cadastrado!");

                    break;

                case 2:

                    System.out.print("Nome: ");
                    String nomeM = sc.nextLine();

                    System.out.print("Idade: ");
                    int idadeM = sc.nextInt();
                    sc.nextLine();

                    System.out.print("CPF: ");
                    String cpfM = sc.nextLine();

                    System.out.print("Especialidade: ");
                    String esp = sc.nextLine();

                    Medico medico = new Medico(nomeM, idadeM, cpfM, esp);

                    medicos.add(medico);
                    pessoas.add(medico);

                    System.out.println("Medico cadastrado!");

                    break;

                case 3:

                    if (pacientes.isEmpty() || medicos.isEmpty()) {
                        System.out.println("Cadastre paciente e medico primeiro.");
                        break;
                    }

                    System.out.println("Escolha paciente:");

                    for (int i = 0; i < pacientes.size(); i++) {
                        System.out.println(i + " - " + pacientes.get(i).nome);
                    }

                    int p = sc.nextInt();

                    System.out.println("Escolha medico:");

                    for (int i = 0; i < medicos.size(); i++) {
                        System.out.println(i + " - " + medicos.get(i).nome);
                    }

                    int m = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Data da consulta: ");
                    String data = sc.nextLine();

                    Consulta c = new Consulta(pacientes.get(p), medicos.get(m), data);

                    consultas.add(c);

                    System.out.println("Consulta agendada!");

                    break;

                case 4:

                    for (Consulta con : consultas) {
                        con.exibirConsulta();
                    }

                    break;

                case 5:

                    for (Pessoa pessoa : pessoas) {
                        pessoa.exibirDados();
                    }

                    break;

            }

        } while (opcao != 6);

        System.out.println("Sistema encerrado.");

    }
}