/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aula18nov;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ROMULOGIOVANINNIDEME
 */
public class Aluno {
    
    public String nome;
    public String cpf;
    public int idade;
    public String genero;
    public String responsavel;
    public double[] notas = new double[4];
    public String matricula;
    public List<Disciplina> disciplinas = new ArrayList<>();
    public Turma turma;
    
    public List<String> ocorrencias = new ArrayList<>();
    
    public List<String> presenca = new ArrayList<>();
    
    //Metodos:
    void verSuasNotas(){
        
        System.out.println("<<<>>>  NOTAS DO ALUNO: " + this.nome + "  <<<>>>");
        
        // Se as notas ainda não foram preenchidas
        boolean semNotas = true;
        for (double n : notas) {
            if (n != 0) { 
                semNotas = false;
                break;
                }
            }
        
        if (semNotas) {
            System.out.println("Nenhuma nota registrada para este aluno.");
            return;
            }
        
        double soma = 0;
        
        System.out.println("\nNotas:");
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Nota " + (i+1) + ": " + notas[i]);
            soma += notas[i];
            }
        
        double media = soma / notas.length;
        
        System.out.println("\nMédia: " + media);
        
        // Situação acadêmica
        if (media >= 7) {
            System.out.println("Situação: APROVADO");
            } else if (media >= 5) {
                System.out.println("Situação: RECUPERAÇÃO");
                } else {
                System.out.println("Situação: REPROVADO");
                }
    }
    
    void consultarFrequencia(){
        
        System.out.println("<<<>>> CONSULTAR FREQUÊNCIA <<<>>>");
        
        if (presenca.isEmpty()) {
            System.out.println("Nenhuma presença registrada para este aluno.");
            return;
            }
        
        System.out.println("Frequência registrada:");
        for (String p : presenca) {
            System.out.println(" - " + p);
            }
        
    }
    
    void consultarHistorico(){
        
        System.out.println("\n<<<>>> CONSULTAR HISTÓRICO ESCOLAR <<<>>>");
        
        // Nome e turma
        System.out.println("Aluno: " + nome);
        
        if (turma != null) {
            System.out.println("Turma: " + turma.identificador);
            } else {
            System.out.println("Turma: Não matriculado");
        }
        
        System.out.println("\n--- Disciplinas ---");
        
        if (disciplinas.isEmpty()) {
            System.out.println("Nenhuma disciplina cadastrada.");
        } else {
            for (Disciplina d : disciplinas) {
                System.out.println(" - " + d.nome);
                }
            }
        
        System.out.println("\n--- Notas ---");
        
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Nota " + (i + 1) + ": " + notas[i]);
            }
        
        System.out.println("\n--- Frequência ---");
        
        if (presenca.isEmpty()) {
            System.out.println("Nenhuma presença registrada.");
        } else {
            for (String p : presenca) {
                System.out.println(" - " + p);
                }
            }
        
        System.out.println("\n--- Ocorrências Disciplinares ---");
        if (ocorrencias.isEmpty()) {
            System.out.println("Nenhuma ocorrência registrada.");
        } else {
            for (String o : ocorrencias) {
                System.out.println(" - " + o);
                }
            }
        
        System.out.println("\n<<<>>> Fim do Histórico <<<>>>");
                
    }
    
    void consultarComprovanteMatricula(){
        
        System.out.println("\n<<<>>> COMPROVANTE DE MATRÍCULA <<<>>>");
        
        System.out.println("Nome: " + nome);
        System.out.println("Matrícula: " + matricula);
        System.out.println("CPF: " + cpf);
        System.out.println("Idade: " + idade);
        System.out.println("Gênero: " + genero);
        System.out.println("Responsável: " + responsavel);
        
        // Exibir turma
        if (turma != null) {
            System.out.println("Turma: " + turma.identificador);
        } else {
            System.out.println("Turma: (não matriculado em nenhuma)");
            }
        
        // Exibir disciplinas
        if (disciplinas.isEmpty()) {
            System.out.println("Disciplinas: Nenhuma disciplina cadastrada.");
        } else {
            System.out.println("Disciplinas:");
            for (Disciplina d : disciplinas) {
                System.out.println(" - " + d.nome);
                }
            }
        
        System.out.println("<<<>>> FIM DO COMPROVANTE <<<>>>\n");
        
              
    }
    
    void consultarGradeDeHorario(){
        
        System.out.println("<<<>>> CONSULTAR GRADE DE HORÁRIO <<<>>>");
        
        if (disciplinas.isEmpty()) {
            System.out.println("Você não está matriculado em nenhuma disciplina.");
            return;
            }
        
        // Lista com os dias fixos da semana
        String[] dias = {"Segunda", "Terça", "Quarta", "Quinta", "Sexta"};
        
        // Para cada dia da semana, vamos procurar disciplinas
        for (String dia : dias) {
            System.out.println("\n--- " + dia.toUpperCase() + " ---");
            
            boolean temDisciplinaNoDia = false;
            
            // Procurando disciplinas do aluno que contenham esse dia no horário
            for (Disciplina d : disciplinas) {
                if (d.horario.toLowerCase().contains(dia.toLowerCase())) {
                    System.out.println("• " + d.nome + " - " + d.horario);
                    temDisciplinaNoDia = true;
                    }
                }
            
            if (!temDisciplinaNoDia) {
                System.out.println("Nenhuma disciplina.");
                }
            }
        }
    
    }
      