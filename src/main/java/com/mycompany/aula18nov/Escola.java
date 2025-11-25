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
public class Escola {
    
    Scanner teclado = new Scanner(System.in);
    
    public List<Professor> professores = new ArrayList<>();
    public List<Turma> turmas = new ArrayList<>();
    public List<Aluno> alunos = new ArrayList<>();
    public List<Colaborador> colaboradores = new ArrayList<>();
    public List<Disciplina> disciplinas = new ArrayList<>();
    
    public String nome;
    public String diretor;
    
    
    //Construtor:
    public Escola (String nome, String diretor){
        this.nome = nome;
        this.diretor = diretor;
    }
    
    
    //Metodos:
    void matricularAluno(){
        
        System.out.println("<<<>>>  MATRICULAR ALUNO  <<<>>>");
        
        Aluno p1 = new Aluno();
        
        System.out.println("Digite as informacoes do aluno: ");
        
       //Nome
        System.out.println("Nome: ");
        p1.nome = teclado.nextLine();
        
        //CPF
        System.out.println("CPF: ");
        p1.cpf = teclado.nextLine();
        
        //Idade
        System.out.println("Idade: ");
        p1.idade = teclado.nextInt();
        teclado.nextLine();
        
        //Genero
        System.out.println("Genero: ");
        p1.genero = teclado.nextLine();
        
        //Responsavel
        System.out.println("Responsavel: ");
        p1.responsavel = teclado.nextLine();
        
        System.out.println("Matricula: ");
        p1.matricula = teclado.nextLine();
        
        //Turma
        
        
        //Verificando se a lista de turmas está vazia:
        if (turmas.isEmpty()) {
            System.out.println("Nenhuma turma cadastrada! Cadastre uma turma antes de matricular alunos.");
            return;
        }
        
        
        
        //Selecionando a turma:
        System.out.println("Selecione a Turma: ");
        for (int i = 0; i < turmas.size(); i++) {
            System.out.println(i + " - " + turmas.get(i).identificador);
            }
        
        int opcao = teclado.nextInt();
        teclado.nextLine();
        
        if (opcao < 0 || opcao >= turmas.size()) {
            System.out.println("Opcao de turma invalida!");
            return;
            }
        
        Turma turmaEscolhida = turmas.get(opcao);
        
        p1.turma = turmaEscolhida;
        turmaEscolhida.alunos.add(p1);

        alunos.add(p1);
        
        System.out.println("Matricula realizada com sucesso!");
    }
    
    void expulsarAluno(){
        
        System.out.println("<<<>>>  EXPULSAR ALUNO:  <<<>>>");
        
        //Verificando se a lista de alunos esta vazia:
        if (alunos.isEmpty()){
            System.out.println("Nao existem alunos matriculados.");
            return;
        }
        
        
        //Mostrar a lista dos alunos e selecionar o aluno:
        
        System.out.println("Selecione o aluno a para expulsar: ");
        for (int i = 0; i< alunos.size(); i++){
            System.out.println(i + " - " + alunos.get(i).nome);
        }
        
               
        
        int opcao = teclado.nextInt();
        teclado.nextLine();
        
        
        if (opcao < 0 || opcao >=alunos.size()){
            System.out.println("Opcao invalida.");
            return;
        }
        
        //Atribuir o aluno escolhido na variavel alunoExpulso, 
        //Removero aluno da turma.
        //Remover o aluno da lista da escola.
        
        Aluno alunoExpulso = alunos.get(opcao);
        
        if (alunoExpulso.turma != null) {
            alunoExpulso.turma.alunos.remove(alunoExpulso);
        }
        
        alunos.remove(alunoExpulso);
        
        System.out.println(" Exclusao de aluno confirmada! ");
    }
    
    void orientarAluno(){
        
        //Verificar se existem alunos e listando com indice:
        
        System.out.println("<<<>>> OCORRENCIA DISCIPLINAR: <<<>>>");
        
        if (alunos.isEmpty()){
            System.out.println("Nenhum aluno cadastrado");
            return;
            }
        
        System.out.println("Selecione um aluno:");
        
        for (int i =0; i< alunos.size(); i++){
            System.out.println(i+ " - " + alunos.get(i).nome);
        }
        
        int opcao = teclado.nextInt();
        teclado.nextLine();
        
        if (opcao <0 || opcao >= alunos.size()){
            System.out.println("Opcao invalida.");
            return;
        }
        
        Aluno escolhido = alunos.get(opcao);
        
        //Escolhendo a punição disciplinar:
        
        System.out.println("Selecione o tipo de ocorrencia:");
        System.out.println("1 - Advertencia.");
        System.out.println("2 - Suspensao.");
        System.out.println("3 - Outro");
        
        int tipo = teclado.nextInt();
        teclado.nextLine();
        
        String ocorrencia = "";
        
        switch (tipo) {
            
            case 1:
                ocorrencia = "Advertencia";
                break;
                
            case 2:
                ocorrencia = "Suspensao";
                break;
             
            case 3:
                ocorrencia = "Outro";
                break;
                
            default:
                System.out.println("Tipo invalido.");
                return;
                
        }
        
        System.out.println("Descreva a ocorrencia: ");
        String descricao = teclado.nextLine();
        
        //Registrando tudo:
        
        String registro = (ocorrencia + " - " + descricao);
        
        escolhido.ocorrencias.add(registro);
        
        System.out.println("Ocorrencia registrada com sucesso!");      
        
                        
         
        }
        
    
    void contratarProfessor(){
        
        System.out.println("<<<>>>  CONTRATAR PROFESSOR <<<>>>");
        
        //Dados do Novo Professor:
        
        System.out.println("Nome: ");
        String nome = teclado.nextLine();
        
        System.out.println("CPF: ");
        String cpf = teclado.nextLine();
        
        System.out.println("Idade: ");
        int idade = teclado.nextInt();
        teclado.nextLine();
        
        System.out.println("Genero: ");
        String genero = teclado.nextLine();
        
        System.out.println("Salario: ");
        double salario = teclado.nextDouble();
        teclado.nextLine();
        
        //Passando os dados para o construtor da Classe Professor:
        
        Professor prof = new Professor(nome, cpf, salario, idade);
        
        prof.genero = genero;
        
        professores.add(prof);
        
        System.out.println("Professor cadastrado com sucesso.");
        
        
        
        
    }
    
    void demitirProfessor(){
        
        System.out.println("<<<>>>  DEMITIR PROFESSOR  <<<>>>>");
        
        //Verificando se existem professores cadastrados.
        
        if (professores.isEmpty()){
            System.out.println("Nenhum professor cadastrado.");
            return;
        }
        
        
        //Listando e escolhendo o professor:
        
        System.out.println("Selecione o professor a ser demitido: ");
        
        for (int i = 0; i < professores.size(); i++){
            System.out.println(i + " - " + professores.get(i).nome + " | CPF: " + professores.get(i).cpf);
            
        }
        
        int opcao = teclado.nextInt();
        teclado.nextLine();
        
        if (opcao < 0 || opcao >= professores.size()){
            System.out.println("Opcao invalida.");
            return;
        }
        
        Professor prof = professores.get(opcao);
        
        
        //Removendo professor das turmas que ele está:
        for (Turma t : prof.turmas){
            t.professores.remove(prof);
        }
        
        //Removendo das disciplinas que ele ministra.
        for (Disciplina d : prof.disciplinas){
            d.professores.remove(prof);
        }
        
        //Removendo da lista principal.
        professores.remove(prof);
        
        System.out.println("Processo de demissao de " + prof.nome + "realizado com susesso.");
        
    }
    
    void suspenderProfessor(){
        
        System.out.println("<<<>>>  SUSPENDER PROFESSOR   <<<>>> ");
        
        if (professores.isEmpty()){
            System.out.println("Nenhum professor cadastrado.");
            return;
        }
        
        System.out.println("Selecione o professor: ");
        for( int i = 0; i < professores.size(); i++ ){
            System.out.println(i+ " - "+ professores.get(i).nome);
        }
        
        int opcao = teclado.nextInt();
        teclado.nextLine();
        
        if (opcao < 0 || opcao >= professores.size()){
            System.out.println("Opcao invalida.");
            return;
        }
        
        Professor prof = professores.get(opcao);
        
        
        System.out.println("Quantidade de dias de suspensao: ");
        int dias = teclado.nextInt();
        teclado.nextLine();
        
        System.out.println("Data da suspensao: (DD/MM/AA: ");
        String data = teclado.nextLine();
        
        System.out.println("Motivo da suspensao: ");
        String motivo = teclado.nextLine();
        
        prof.suspenso = true;
        prof.diasSuspenso = dias;
        prof.dataSuspensao = data;
        
        //Registrando a suspensao na fica disciplinar do professor:
        
        String registro = ("Suspensao de "+ dias + " dias, em "+ data +" - Motivo:"+ motivo);
        prof.fichaDisciplinar.add(registro);
        
        System.out.println("Processo de suspensao concluido com sucesso.");
    }
    
    void reativarProfessor(){
        System.out.println("<<<>>>  REATIVAR PROFESSOR: <<<>>>:");
        
        if (professores.isEmpty()){
            System.out.println("Nenhum professor cadastrado.");
            return;
            
        }
        
        //Lista de professores suspensos:
        System.out.println("Professores suspensos: ");
        List<Professor> suspensos = new ArrayList<>();
        
        for (int i = 0; i < professores.size(); i++){
            System.out.println(suspensos.size()+ " - " + professores.get(i).nome);
            suspensos.add(professores.get(i));
        }
        
        if (suspensos.isEmpty()){
            System.out.println("Nenhum professor está suspenso.");
            return;
        }
        System.out.println("Escolha um professor para reativar: ");
        
        int opcao = teclado.nextInt();
        teclado.nextLine();
        
        if (opcao < 0 || opcao >= suspensos.size()){
            System.out.println("opcao invalida.");
            return;
        }
        
        Professor prof = suspensos.get(opcao);
        
        
        //Reativando:
        prof.suspenso = false;
        prof.diasSuspenso = 0;
        prof.dataSuspensao = "";
        
        String registro = ("Reativacao do provessor.");
        
        prof.fichaDisciplinar.add(registro);
        
        System.out.println("Professor "+ prof.nome + "reativado com sucesso.");
    }
    
    void contratarColaborador(){
        
        System.out.println("<<<>>>  CONTRATAR COLABORADOR  <<<>>> ");
        
        Colaborador c = new Colaborador();
        
        //Incluindo os dados:
        System.out.println("Nome: ");
        c.nome = teclado.nextLine();
        
        System.out.println("CPF: ");
        c.cpf = teclado.nextLine();
        
        System.out.println("Idade: ");
        c.idade = teclado.nextInt();
        teclado.nextLine();
        
        System.out.println("Genero: ");
        c.genero = teclado.nextLine();
        
        System.out.println("Cargo: ");
        c.cargo = teclado.nextLine();
        
        System.out.println("Salario: ");
        c.salario = teclado.nextDouble();
        teclado.nextLine();
        
        
        //Adicionando a lista da escola:
        
        colaboradores.add(c);
        
        System.out.println("Colaborador contratado com sucesso.");
        
    }
    
    void demitirColaborador(){
        
        System.out.println("<<<>>>  DEMITIR COLABORADOR  <<<>>>");
        
        if (colaboradores.isEmpty()){
            System.out.println("Nenhum colaborador cadastrado.");
            return;
        }
        
        System.out.println("Selecione um colaborador:");
        for (int i = 0; i < colaboradores.size(); i++){
            System.out.println(i +" - " + colaboradores.get(i).nome + " | Cargo: "+ colaboradores.get(i).cargo);
                                 
        }
        
        int opcao = teclado.nextInt();
        teclado.nextLine();
        
        if (opcao < 0 || opcao >= colaboradores.size()){
            System.out.println("Opcao invalida");
            return;
        }
        
        Colaborador c = colaboradores.get(opcao);
        
        colaboradores.remove(c);
        
        System.out.println("Colaborador demitido com sucesso.");
    }
    
    void suspenderColaborador(){
        System.out.println("<<<>>>  SUSPENDER COLABORADOR <<<>>>");
        
        if (colaboradores.isEmpty()){
            System.out.println("Nenhum colaborador cadastrado.");
            return;
    }
        System.out.println("Selecione o colaborador: ");
        for (int i = 0; i < colaboradores.size(); i++){
            System.out.println(i + " - " + colaboradores.get(i).nome);
    }
        int opcao = teclado.nextInt();
        teclado.nextLine();
        
        if (opcao < 0 || opcao >= colaboradores.size()){
            System.out.println("Opcao invalida.");
            return;
    }
        Colaborador col = colaboradores.get(opcao);
        System.out.println("Quantidade de dias de suspensao: ");
        int dias = teclado.nextInt();
        teclado.nextLine();
        
        System.out.println("Data da suspensao (DD/MM/AA): ");
        String data = teclado.nextLine();
        
        System.out.println("Motivo da suspensao: ");
        String motivo = teclado.nextLine();
        
        col.suspenso = true;
        col.diasSuspensao = dias;
        col.dataSuspensao = data;
        
        // Registrando na ficha disciplinar
        String registro = "Suspensao de " + dias + " dias, em " + data + " - Motivo: " + motivo;
        col.fichaDisciplinar.add(registro);
        
        System.out.println("Processo de suspensao concluido com sucesso.");
}
    
    void reativarColaborador() {
        
        System.out.println("<<<>>> REATIVAR COLABORADOR <<<>>>");
        
        if (colaboradores.isEmpty()) {
            System.out.println("Nenhum colaborador cadastrado.");
            return;
    }
        
        // Lista de colaboradores suspensos
        List<Colaborador> suspensos = new ArrayList<>();
        for (Colaborador c : colaboradores) {
            if (c.suspenso) {
                suspensos.add(c);
            }
        }
        if (suspensos.isEmpty()) {
            System.out.println("Nenhum colaborador está suspenso.");
            return;
        }

        System.out.println("Selecione um colaborador para reativar:");
            for (int i = 0; i < suspensos.size(); i++) {
            System.out.println(i + " - " + suspensos.get(i).nome);
            }

        int opcao = teclado.nextInt();
        teclado.nextLine();

        if (opcao < 0 || opcao >= suspensos.size()) {
            System.out.println("Opção inválida.");
            return;
        }

        Colaborador col = suspensos.get(opcao);

        // Reativando o colaborador
        col.suspenso = false;
        col.diasSuspensao = 0;
        col.dataSuspensao = "";

        String registro = "Reativação do colaborador.";
        col.fichaDisciplinar.add(registro);

        System.out.println("Colaborador " + col.nome + " reativado com sucesso.");
}


        
        
        
 
    
    void definirEscalaDoColaborador(){
        
        System.out.println("<<<>>> DEFINIR ESCALA DO COLABORADOR <<<>>>");
        
        if (colaboradores.isEmpty()) {
            System.out.println("Nenhum colaborador cadastrado.");
            return;
        }

        System.out.println("Selecione um colaborador para definir a escala:");
        for (int i = 0; i < colaboradores.size(); i++) {
            System.out.println(i + " - " + colaboradores.get(i).nome + " | Cargo: " + colaboradores.get(i).cargo);
        }

        int opcao = teclado.nextInt();
        teclado.nextLine();

        if (opcao < 0 || opcao >= colaboradores.size()) {
            System.out.println("Opção inválida.");
            return;
        }

        Colaborador col = colaboradores.get(opcao);

        System.out.println("Digite a escala de trabalho (ex: Segunda a Sexta, 08:00 - 17:00):");
        String escala = teclado.nextLine();

        col.escala = escala;

        System.out.println("Escala definida com sucesso para " + col.nome + ": " + col.escala);
        
    }
    
    void listarAlunosPorTurma() {
    System.out.println("<<<>>> LISTA DE ALUNOS POR TURMA <<<>>>");

    if (turmas.isEmpty()) {
        System.out.println("Nenhuma turma cadastrada na escola.");
        return;
    }

    for (Turma t : turmas) {
        System.out.println("\nTurma: " + t.identificador);

        if (t.alunos.isEmpty()) {
            System.out.println("Nenhum aluno nesta turma.");
        } else {
            for (Aluno a : t.alunos) {
                System.out.println(" - " + a.nome + " | Matrícula: " + a.matricula);
            }
        }
    }
}
}
    
    

