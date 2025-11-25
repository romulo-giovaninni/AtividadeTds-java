/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aula18nov;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author ROMULOGIOVANINNIDEME
 */
public class Turma {
    
    public String identificador;
    public List<Aluno> alunos = new ArrayList<>();
    public String horario;
    public String local;
    public List<Professor> professores = new ArrayList<>();
    
    public int limiteDeAlunos = 30;
    
    
    
    
    //Metodos:
    void definirLimiteDeAlunos(){
        
        Scanner teclado = new Scanner(System.in);
        
        System.out.println("<<<>>> DEFINIR LIMITE DE ALUNOS DA TURMA <<<>>>");
        
        System.out.println("Limite atual: " + limiteDeAlunos);
        
        System.out.print("Digite o novo limite: ");
        int novoLimite = teclado.nextInt();
        teclado.nextLine();
        
        if (novoLimite <= 0) {
        System.out.println("O limite deve ser maior que zero.");
        return;
        }
        
        // Verifica se já há mais alunos do que o limite novo
        if (alunos.size() > novoLimite) {
            System.out.println("Não é possível definir esse limite.");
            System.out.println("A turma já possui " + alunos.size() + " alunos.");
            return;
            }
        
        limiteDeAlunos = novoLimite;
        
        System.out.println("Limite atualizado com sucesso! Novo limite: " + limiteDeAlunos);
              
    }
    
    void inserirProfessorNaTurma(Escola escola){
        
        Scanner teclado = new Scanner(System.in);

    if (escola.professores.isEmpty()) {
        System.out.println("Nenhum professor cadastrado na escola.");
        return;
    }

    System.out.println("Selecione o professor para adicionar na turma:");
    for (int i = 0; i < escola.professores.size(); i++) {
        System.out.println(i + " - " + escola.professores.get(i).nome);
    }

    int opc = teclado.nextInt();
    teclado.nextLine();

    if (opc < 0 || opc >= escola.professores.size()) {
        System.out.println("Opção inválida.");
        return;
    }

    Professor prof = escola.professores.get(opc);

    // Adiciona à turma
    professores.add(prof);

    // Adiciona a turma ao professor
    prof.turmas.add(this);

    System.out.println("Professor " + prof.nome 
        + " adicionado com sucesso à turma " + identificador);
  
    }
    
    void inserirAlunosNaTurma( Escola escola){
        
        Scanner teclado = new Scanner(System.in);
        
        if (escola.alunos.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado na escola.");
            return;
            }
        
        System.out.println("Selecione o aluno para adicionar à turma:");
        for (int i = 0; i < escola.alunos.size(); i++) {
            System.out.println(i + " - " + escola.alunos.get(i).nome);
            }
        
        int opc = teclado.nextInt();
        teclado.nextLine();
        
        if (opc < 0 || opc >= escola.alunos.size()) {
            System.out.println("Opção inválida.");
            return;
            }
        
        Aluno aluno = escola.alunos.get(opc);
        
        // Impedir aluno duplicado na turma
        if (alunos.contains(aluno)) {
            System.out.println("O aluno já está nesta turma!");
            return;
            }
        
        // Impedir aluno matriculado em outra turma
        if (aluno.turma != null) {
            System.out.println("Este aluno já está matriculado na turma " + aluno.turma.identificador);
            return;
            }
        
        alunos.add(aluno);
        aluno.turma = this;
        
        System.out.println("Aluno " + aluno.nome + " adicionado com sucesso à turma " + identificador);
        
    }
    
    void removerProfessorNaTurma(){
        
        Scanner teclado = new Scanner(System.in);
        
        // Verifica se a turma possui algum professor
        if (professores.isEmpty()) {
            System.out.println("Nenhum professor atribuído a esta turma.");
            return;
            }
        
        System.out.println("Selecione o professor para remover da turma:");
        for (int i = 0; i < professores.size(); i++) {
            System.out.println(i + " - " + professores.get(i).nome);
            }
        
        int opc = teclado.nextInt();
        teclado.nextLine();
        
        if (opc < 0 || opc >= professores.size()) {
            System.out.println("Opção inválida.");
            return;
            }
        
        Professor prof = professores.get(opc);
        
        // Remove da turma
        professores.remove(prof);
        
        // Remove esta turma da lista do professor removido
        prof.turmas.remove(this);
        
        System.out.println("Professor " + prof.nome + " removido com sucesso da turma " + identificador);
        
    }
    
    void removerAlunosnaTurma(){
        
        Scanner teclado = new Scanner(System.in);
        
        // Verifica se a turma tem alunos
        if (alunos.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado nesta turma.");
            return;
            }
        
        System.out.println("Selecione o aluno que deseja remover da turma:");
        
        for (int i = 0; i < alunos.size(); i++) {
            System.out.println(i + " - " + alunos.get(i).nome);
            }
        
        int opc = teclado.nextInt();
        teclado.nextLine();
        
        if (opc < 0 || opc >= alunos.size()) {
            System.out.println("Opção inválida.");
            return;
            }
        
        Aluno aluno = alunos.get(opc);
        
        // Remove o aluno da turma
        alunos.remove(aluno);
        
        // Remove a turma do aluno removido
        aluno.turma = null;
        
        System.out.println("Aluno " + aluno.nome + " removido com sucesso da turma " + identificador);
        
    }
    
    
}
