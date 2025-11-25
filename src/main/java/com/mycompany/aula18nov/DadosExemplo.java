/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aula18nov;

import java.util.Arrays;

/**
 *
 * @author Romulo
 */
public class DadosExemplo {
    
     public static Escola criarEscolaComDados() {
        Escola escola = new Escola("Escola Modelo", "Diretor João");

        // ================== PROFESSORES ==================
        Professor prof1 = new Professor("Ana Souza", "12345678900", 3500, 35);
        Professor prof2 = new Professor("Carlos Lima", "98765432100", 4000, 42);
        Professor prof3 = new Professor("Beatriz Martins", "11223344556", 3800, 39);

        escola.professores.addAll(Arrays.asList(prof1, prof2, prof3));

        // ================== ALUNOS ==================
        Aluno a1 = new Aluno(); a1.nome = "Joao Silva"; a1.cpf = "11122233344"; a1.idade = 15; a1.matricula = "2025-001";
        Aluno a2 = new Aluno(); a2.nome = "Maria Oliveira"; a2.cpf = "55566677788"; a2.idade = 16; a2.matricula = "2025-002";
        Aluno a3 = new Aluno(); a3.nome = "Lucas Santos"; a3.cpf = "99988877766"; a3.idade = 15; a3.matricula = "2025-003";
        Aluno a4 = new Aluno(); a4.nome = "Camila Pereira"; a4.cpf = "44455566677"; a4.idade = 16; a4.matricula = "2025-004";
        Aluno a5 = new Aluno(); a5.nome = "Rafael Costa"; a5.cpf = "22233344455"; a5.idade = 15; a5.matricula = "2025-005";

        escola.alunos.addAll(Arrays.asList(a1,a2,a3,a4,a5));

        // ================== TURMAS ==================
        Turma t1 = new Turma(); t1.identificador = "Turma A";
        Turma t2 = new Turma(); t2.identificador = "Turma B";
        Turma t3 = new Turma(); t3.identificador = "Turma C";

        escola.turmas.addAll(Arrays.asList(t1,t2,t3));

        // ================== DISCIPLINAS ==================
        Disciplina d1 = new Disciplina(); d1.nome = "Matemática"; d1.horario = "Segunda e Quarta 08:00-10:00";
        Disciplina d2 = new Disciplina(); d2.nome = "Português"; d2.horario = "Terça e Quinta 10:00-12:00";
        Disciplina d3 = new Disciplina(); d3.nome = "História"; d3.horario = "Quarta e Sexta 13:00-15:00";

        escola.disciplinas.addAll(Arrays.asList(d1,d2,d3));

        // ================== VINCULOS PROFESSORES ==================
        d1.professores.add(prof1); prof1.disciplinas.add(d1);
        d2.professores.add(prof2); prof2.disciplinas.add(d2);
        d3.professores.add(prof3); prof3.disciplinas.add(d3);

        // ================== VINCULOS ALUNOS E TURMAS ==================
        t1.alunos.addAll(Arrays.asList(a1,a2)); a1.turma=t1; a2.turma=t1;
        t2.alunos.addAll(Arrays.asList(a3,a4)); a3.turma=t2; a4.turma=t2;
        t3.alunos.add(a5); a5.turma=t3;

        // ================== VINCULOS DISCIPLINAS E ALUNOS ==================
        d1.alunos.addAll(Arrays.asList(a1,a3,a5)); a1.disciplinas.add(d1); a3.disciplinas.add(d1); a5.disciplinas.add(d1);
        d2.alunos.addAll(Arrays.asList(a2,a4)); a2.disciplinas.add(d2); a4.disciplinas.add(d2);
        d3.alunos.addAll(Arrays.asList(a1,a2,a3,a5)); a1.disciplinas.add(d3); a2.disciplinas.add(d3); a3.disciplinas.add(d3); a5.disciplinas.add(d3);

        // ================== NOTAS ==================
        a1.notas = new double[]{8.5, 7.0, 9.0, 6.5};
        a2.notas = new double[]{7.0, 5.5, 6.0, 8.0};
        a3.notas = new double[]{9.0, 8.5, 7.5, 10.0};
        a4.notas = new double[]{6.0, 5.0, 7.0, 6.5};
        a5.notas = new double[]{7.5, 8.0, 6.5, 9.0};

        // ================== PRESENÇAS ==================
        a1.presenca.addAll(Arrays.asList("01/11/2025 - Presente","03/11/2025 - Falta"));
        a2.presenca.addAll(Arrays.asList("01/11/2025 - Presente","03/11/2025 - Presente"));
        a3.presenca.addAll(Arrays.asList("01/11/2025 - Falta","03/11/2025 - Presente"));
        a4.presenca.addAll(Arrays.asList("01/11/2025 - Presente","03/11/2025 - Falta"));
        a5.presenca.addAll(Arrays.asList("01/11/2025 - Presente","03/11/2025 - Presente"));

        // ================== OCORRÊNCIAS ==================
        a1.ocorrencias.add("Aviso de disciplina em Matemática");
        a4.ocorrencias.add("Atraso em Português");
        a5.ocorrencias.add("Falta justificada em História");

        return escola;
    }
    
}
