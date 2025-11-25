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
public class Disciplina {
    
    public String nome;
    public String horario;
    public List<Professor> professores = new ArrayList<>();
    public List<Turma> turmas = new ArrayList<>();
    public List<Aluno> alunos = new ArrayList<>();
    
    
    //Metodos:
    
    void exibirGradeDeHorario(){
        
        System.out.println("<<<>>> GRADE DE HORÁRIO DA DISCIPLINA: " + nome + " <<<>>>");
        
        // Verificando se existem turmas cadastradas nesta disciplina
        if (turmas.isEmpty()) {
            System.out.println("Nenhuma turma está associada a esta disciplina.");
            return;
        }
    
        // Percorre a lista de turmas e exibe informações
        for (int i = 0; i < turmas.size(); i++) {
            Turma t = turmas.get(i);
            System.out.println((i + 1) + " - Turma: " + t.identificador + " | Horário: " + t.horario + " | Local: " + t.local);
    }
}

        
    
    
    void exibirProfessor(){
        
        System.out.println("Professores da disciplina: " + nome);

        if (professores.isEmpty()) {
            System.out.println("Nenhum professor cadastrado para esta disciplina.");
            return;
        }

        for (int i = 0; i < professores.size(); i++) {
            Professor p = professores.get(i);
            System.out.println((i + 1) + " - " + p.nome + " | CPF: " + p.cpf);
        }
        
    }
    
}
