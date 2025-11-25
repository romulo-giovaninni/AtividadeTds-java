/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aula18nov;

import java.util.Scanner;

/**
 *
 * @author Romulo
 */
public class Main {
    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);

        // ================== CRIA TODOS OS DADOS DE EXEMPLO ==================
        Escola escola = DadosExemplo.criarEscolaComDados();
        
        //---------------------------------------------------------

         boolean sair = false;

        while (!sair) {
            System.out.println("\n--- MENU PRINCIPAL ---");
            System.out.println("1 - Escola");
            System.out.println("2 - Professor");
            System.out.println("3 - Aluno");
            System.out.println("4 - Colaborador");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            int opc = teclado.nextInt();
            teclado.nextLine();

            switch (opc) {
                case 1: menuEscola(escola, teclado); break;
                case 2: menuProfessor(escola, teclado); break;
                case 3: menuAluno(escola, teclado); break;
                case 4: menuColaborador(escola, teclado); break;
                case 0: sair = true; break;
                default: System.out.println("Opção inválida.");
            }
        }

        System.out.println("Programa encerrado.");
    }

    // ------------------ MENU ESCOLA ------------------
    static void menuEscola(Escola escola, Scanner teclado) {
        boolean voltar = false;
        while (!voltar) {
            System.out.println("\n--- MENU ESCOLA ---");
            System.out.println("1 - Contratar Professor");
            System.out.println("2 - Demitir Professor");
            System.out.println("3 - Suspender Professor");
            System.out.println("4 - Reativar Professor");
            System.out.println("5 - Matricular Aluno");
            System.out.println("6 - Expulsar Aluno");
            System.out.println("7 - Contratar Colaborador");
            System.out.println("8 - Demitir Colaborador");
            System.out.println("9 - Criar Turma");
            System.out.println("10 - Listar Professores");
            System.out.println("11 - Listar Alunos");
            System.out.println("12 - Listar Colaboradores");
            System.out.println("13 - Listar Turmas");
            System.out.println("0 - Voltar");
            System.out.print("Escolha uma opção: ");
            int opc = teclado.nextInt();
            teclado.nextLine();

            switch (opc) {
                case 1: escola.contratarProfessor(); break;
                case 2: escola.demitirProfessor(); break;
                case 3: escola.suspenderProfessor(); break;
                case 4: escola.reativarProfessor(); break;
                case 5: escola.matricularAluno(); break;
                case 6: escola.expulsarAluno(); break;
                case 7: escola.contratarColaborador(); break;
                case 8: escola.demitirColaborador(); break;
                case 9:
                    System.out.print("Digite o identificador da nova turma: ");
                    String id = teclado.nextLine();
                    Turma t = new Turma();
                    t.identificador = id;
                    escola.turmas.add(t);
                    System.out.println("Turma criada com sucesso.");
                    break;
                case 10:
                    System.out.println("--- Lista de Professores ---");
                    for (Professor p : escola.professores) {
                        System.out.println(" - " + p.nome + (p.suspenso ? " (Suspenso)" : ""));
                    }
                    break;
                case 11:
                    System.out.println("--- Lista de Alunos ---");
                    for (Aluno a : escola.alunos) {
                        System.out.println(" - " + a.nome + " | Turma: " + (a.turma != null ? a.turma.identificador : "Não matriculado"));
                    }
                    break;
                case 12:
                    System.out.println("--- Lista de Colaboradores ---");
                    for (Colaborador c : escola.colaboradores) {
                        System.out.println(" - " + c.nome + " | Cargo: " + c.cargo);
                    }
                    break;
                case 13:
                    System.out.println("--- Lista de Turmas ---");
                    for (Turma turma : escola.turmas) {
                        System.out.println(" - " + turma.identificador + " | Alunos: " + turma.alunos.size() + " | Professores: " + turma.professores.size());
                    }
                    break;
                case 0: voltar = true; break;
                default: System.out.println("Opção inválida.");
            }
        }
    }

    // ------------------ MENU PROFESSOR ------------------
    static void menuProfessor(Escola escola, Scanner teclado) {
        if (escola.professores.isEmpty()) {
            System.out.println("Nenhum professor cadastrado.");
            return;
        }

        System.out.println("--- Selecionar Professor ---");
        for (int i = 0; i < escola.professores.size(); i++) {
            Professor p = escola.professores.get(i);
            System.out.println(i + " - " + p.nome + (p.suspenso ? " (Suspenso)" : ""));
        }
        int opcProf = teclado.nextInt();
        teclado.nextLine();
        if (opcProf < 0 || opcProf >= escola.professores.size()) {
            System.out.println("Opção inválida.");
            return;
        }
        Professor professor = escola.professores.get(opcProf);

        boolean voltar = false;
        while (!voltar) {
            System.out.println("\n--- MENU DO PROFESSOR " + professor.nome + " ---");
            System.out.println("1 - Verificar disciplinas");
            System.out.println("2 - Inserir notas");
            System.out.println("3 - Colocar presença");
            System.out.println("4 - Verificar presença");
            System.out.println("5 - Verificar cronograma das disciplinas");
            System.out.println("6 - Definir situação acadêmica do aluno");
            System.out.println("0 - Voltar");
            System.out.print("Escolha uma opção: ");
            int opc = teclado.nextInt();
            teclado.nextLine();

            switch (opc) {
                case 1: professor.verificarDisciplina(); break;
                case 2: professor.inserirNotas(); break;
                case 3: professor.colocarPresenca(); break;
                case 4: professor.verificarPresenca(); break;
                case 5: professor.verificarCronogramaDasDisciplinas(); break;
                case 6: professor.definirSituacaoAcademicaDoAluno(); break;
                case 0: voltar = true; break;
                default: System.out.println("Opção inválida.");
            }
        }
    }

    // ------------------ MENU ALUNO ------------------
    static void menuAluno(Escola escola, Scanner teclado) {
        if (escola.alunos.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }

        System.out.println("--- Selecionar Aluno ---");
        for (int i = 0; i < escola.alunos.size(); i++) {
            Aluno a = escola.alunos.get(i);
            System.out.println(i + " - " + a.nome);
        }
        int opcAluno = teclado.nextInt();
        teclado.nextLine();
        if (opcAluno < 0 || opcAluno >= escola.alunos.size()) {
            System.out.println("Opção inválida.");
            return;
        }
        Aluno aluno = escola.alunos.get(opcAluno);

        boolean voltar = false;
        while (!voltar) {
            System.out.println("\n--- MENU DO ALUNO " + aluno.nome + " ---");
            System.out.println("1 - Ver suas notas");
            System.out.println("2 - Consultar frequência");
            System.out.println("3 - Consultar histórico escolar");
            System.out.println("4 - Consultar comprovante de matrícula");
            System.out.println("5 - Consultar grade de horário");
            System.out.println("0 - Voltar");
            System.out.print("Escolha uma opção: ");
            int opc = teclado.nextInt();
            teclado.nextLine();

            switch (opc) {
                case 1: aluno.verSuasNotas(); break;
                case 2: aluno.consultarFrequencia(); break;
                case 3: aluno.consultarHistorico(); break;
                case 4: aluno.consultarComprovanteMatricula(); break;
                case 5: aluno.consultarGradeDeHorario(); break;
                case 0: voltar = true; break;
                default: System.out.println("Opção inválida.");
            }
        }
    }

    // ------------------ MENU COLABORADOR ------------------
    static void menuColaborador(Escola escola, Scanner teclado) {
        if (escola.colaboradores.isEmpty()) {
            System.out.println("Nenhum colaborador cadastrado.");
            return;
        }

        System.out.println("--- Selecionar Colaborador ---");
        for (int i = 0; i < escola.colaboradores.size(); i++) {
            Colaborador c = escola.colaboradores.get(i);
            System.out.println(i + " - " + c.nome);
        }
        int opcCol = teclado.nextInt();
        teclado.nextLine();
        if (opcCol < 0 || opcCol >= escola.colaboradores.size()) {
            System.out.println("Opção inválida.");
            return;
        }
        Colaborador colaborador = escola.colaboradores.get(opcCol);

        boolean voltar = false;
        while (!voltar) {
            System.out.println("\n--- MENU DO COLABORADOR " + colaborador.nome + " ---");
            System.out.println("1 - Bater ponto");
            System.out.println("2 - Verificar escala de trabalho");
            System.out.println("0 - Voltar");
            System.out.print("Escolha uma opção: ");
            int opc = teclado.nextInt();
            teclado.nextLine();

            switch (opc) {
                case 1: colaborador.baterPonto(); break;
                case 2: colaborador.verificarEscalaDeTrabalho(); break;
                case 0: voltar = true; break;
                default: System.out.println("Opção inválida.");
            }
        }
    }
}
