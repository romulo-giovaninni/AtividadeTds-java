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
public class Professor {
    
    public String nome;
    public String cpf;
    public int idade;
    public String genero;
    public double salario;
    public List<Disciplina> disciplinas = new ArrayList<>();
    public List<Turma> turmas = new ArrayList<>();
    
    //Situacao disciplinar do professor
    public boolean suspenso = false;
    public int diasSuspenso = 0;
    public String dataSuspensao = "";
    public List<String> fichaDisciplinar = new ArrayList<>();

    
    
    
    //Construtor:
    public Professor (String nome, String cpf, double salario, int idade){
        this.nome = nome;
        this.cpf = cpf;
        this.genero = null;
        this.salario = salario;
        this.idade = idade;
    }
        
        //Metodos:
        
        void verificarDisciplina(){
            
            System.out.println("<<<>>> VERIFICAR DISCIPLINA DO PROFESSOR "+ nome +" <<<>>>");
            
            if (disciplinas.isEmpty()){
                System.out.println("Nenhuma disciplina cadastrada para esse professor.");
                return;
            }
            
            for (int i = 0; i < disciplinas.size(); i++){
                Disciplina d = disciplinas.get(i);
                System.out.println((i +1) + " - " + d.nome + "| Horario: " + d.horario);
            }
        }
        
        void inserirNotas(){
            
            
            Scanner teclado = new Scanner(System.in);
            
            System.out.println("<<<>>> INSERIR NOTAS <<<>>>");
            
            // Verificando se o professor possui disciplinas
            
            if (disciplinas.isEmpty()) {
                System.out.println("Este professor não ministra nenhuma disciplina.");
                return;
                }
            
            // Listando as disciplinas do professor
            System.out.println("Selecione a disciplina:");
            for (int i = 0; i < disciplinas.size(); i++) {
                System.out.println(i + " - " + disciplinas.get(i).nome);
                }
            
            int opcaoDisciplina = teclado.nextInt();
            teclado.nextLine();
            
            if (opcaoDisciplina < 0 || opcaoDisciplina >= disciplinas.size()) {
                System.out.println("Opção inválida.");
                return;
                }
            
            Disciplina d = disciplinas.get(opcaoDisciplina);
            
            // Verificando se existem alunos na disciplina
            if (d.alunos.isEmpty()) {
                System.out.println("Nenhum aluno matriculado nessa disciplina.");
                return;
                }
            
            // Inserir notas
            for (Aluno a : d.alunos) {
                System.out.println("Inserindo notas para o aluno: " + a.nome);
                for (int n = 0; n < a.notas.length; n++) {
                    double nota;
                    
                    // Validação da nota — só sai quando for válida
                    do {
                        System.out.print("Nota " + (n + 1) + " (0 a 10): ");
                        nota = teclado.nextDouble();
                        teclado.nextLine();
                        
                        if (nota < 0 || nota > 10) {
                            System.out.println("Nota inválida! A nota deve ser entre 0 (zero) e 10 (dez).");
                            }
                        } while (nota < 0 || nota > 10);
                    a.notas[n] = nota;
                    }
                
                System.out.println("Notas inseridas com sucesso!");
                }
        }
        
        
        void colocarPresenca(){
            
            Scanner teclado = new Scanner(System.in);
            
            System.out.println("<<<>>> REGISTRAR PRESENÇA <<<>>>");
            
            // Verificando disciplinas do professor
            if (disciplinas.isEmpty()) {
                System.out.println("Você não ministra nenhuma disciplina.");
                return;
                }
            // Escolher disciplina
            System.out.println("Selecione a disciplina:");
            for (int i = 0; i < disciplinas.size(); i++) {
                System.out.println(i + " - " + disciplinas.get(i).nome);
                }
            
            int opcaoDisc = teclado.nextInt();
            teclado.nextLine();
            
            if (opcaoDisc < 0 || opcaoDisc >= disciplinas.size()) {
                System.out.println("Opção inválida.");
                return;
                }
            
            Disciplina d = disciplinas.get(opcaoDisc);
            
            // Verificando se existem alunos
            if (d.alunos.isEmpty()) {
                System.out.println("Nenhum aluno matriculado nesta disciplina.");
                return;
                }
            
            // Registrar presença
            System.out.print("Digite a data da aula (DD/MM/AA): ");//Nao ia colocar por data, mas pra ficar mais bonitinho...
            String data = teclado.nextLine();
            
            for (Aluno a : d.alunos) {
                System.out.println("Aluno: " + a.nome + " (P = presente | F = falta)");
                String entrada = teclado.nextLine().toUpperCase();
                
                if (!entrada.equals("P") && !entrada.equals("F")) {
                    System.out.println("Opcao invalida. Digite apenas P ou F.");
                    return;
                    }
                
                String registro = (data + " - " + (entrada.equals("P") ? "Presente" : "Falta"));
                
                a.presenca.add(registro);
                }
            
            System.out.println("Presença registrada com sucesso!");
            
            }
        
       void verificarCronogramaDasDisciplinas(){
           
           System.out.println("<<<>>>  CRONOGRAMA DAS DISCIPLINAS <<<>>>");
           
           // Verificar se o professor ministra alguma disciplina
           if (disciplinas.isEmpty()) {
               System.out.println("Este professor não ministra nenhuma disciplina.");
               return;
               }
           
           // Listar as disciplinas do professor
           System.out.println("Selecione a disciplina:");
           for (int i = 0; i < disciplinas.size(); i++) {
               System.out.println(i + " - " + disciplinas.get(i).nome);
               }
           
           Scanner teclado = new Scanner(System.in);
           int opcao = teclado.nextInt();
           teclado.nextLine();
           
           if (opcao < 0 || opcao >= disciplinas.size()) {
               System.out.println("Opção inválida!");
               return;
               }
           
           Disciplina d = disciplinas.get(opcao);
           
           // Verificar se essa disciplina está vinculada a alguma turma
           if (d.turmas.isEmpty()) {
               System.out.println("Essa disciplina não está atribuída a nenhuma turma.");
               return;
               }
           
           // Exibir cronograma
           System.out.println("Cronograma da disciplina: " + d.nome);
           System.out.println("Horário: " + d.horario);
           System.out.println("Turmas:");
           
           for (Turma t : d.turmas) {
               System.out.println("- Turma: " + t.identificador);
               }
           
           }
       
       void verificarPresenca(){
           
           Scanner teclado = new Scanner(System.in);
           
           System.out.println("<<<>>> VERIFICAR PRESENÇA <<<>>>");
           
           // Verifica se o professor ministra alguma disciplina
           if (disciplinas.isEmpty()) {
               System.out.println("Este professor não ministra nenhuma disciplina.");
               return;
               }
           
           // Lista disciplinas
           System.out.println("Selecione a disciplina:");
           for (int i = 0; i < disciplinas.size(); i++) {
               System.out.println(i + " - " + disciplinas.get(i).nome);
               }
           
           int opcDisciplina = teclado.nextInt();
           teclado.nextLine();
           
           if (opcDisciplina < 0 || opcDisciplina >= disciplinas.size()) {
               System.out.println("Opção inválida.");
               return;
               }
           
           Disciplina d = disciplinas.get(opcDisciplina);
           
           // Verifica se a disciplina possui alunos
           if (d.alunos.isEmpty()) {
               System.out.println("Nenhum aluno matriculado nessa disciplina.");
               return;
               }
           
           // Seleciona aluno
           System.out.println("Selecione o aluno:");
           for (int i = 0; i < d.alunos.size(); i++) {
               System.out.println(i + " - " + d.alunos.get(i).nome);
               }
           
           int opcAluno = teclado.nextInt();
           teclado.nextLine();
           
           if (opcAluno < 0 || opcAluno >= d.alunos.size()) {
               System.out.println("Opção inválida.");
               return;
               }
           
           Aluno a = d.alunos.get(opcAluno);
           
           // Exibir presença
           System.out.println("\n<<<>>> PRESENÇAS DO ALUNO: " + a.nome + " <<<>>>");
           
           if (a.presenca.isEmpty()) {
               System.out.println("Nenhuma presença registrada.");
               return;
               }
           
           for (String registro : a.presenca) {
               System.out.println(" - " + registro);
               }
                     
       }
       
       void definirSituacaoAcademicaDoAluno(){
           
           Scanner teclado = new Scanner(System.in);
           
           System.out.println("<<<>>> DEFINIR SITUAÇÃO ACADÊMICA DO ALUNO <<<>>>");
           
           // Verifica se o professor tem disciplinas
           if (disciplinas.isEmpty()) {
               System.out.println("Este professor não ministra nenhuma disciplina.");
               return;
               }
           
           // Selecionar disciplina
           System.out.println("Selecione a disciplina:");
           for (int i = 0; i < disciplinas.size(); i++) {
               System.out.println(i + " - " + disciplinas.get(i).nome);
               }
           
           int opcDisciplina = teclado.nextInt();
           teclado.nextLine();
           
           if (opcDisciplina < 0 || opcDisciplina >= disciplinas.size()) {
               System.out.println("Opção inválida.");
               return;
               }
           
           Disciplina d = disciplinas.get(opcDisciplina);
           
           // Verifica alunos da disciplina
           if (d.alunos.isEmpty()) {
               System.out.println("Nenhum aluno matriculado nessa disciplina.");
               return;
               }
           
           // Selecionar aluno
           System.out.println("Selecione o aluno:");
           for (int i = 0; i < d.alunos.size(); i++) {
               System.out.println(i + " - " + d.alunos.get(i).nome);
               }
           
           int opcAluno = teclado.nextInt();
           teclado.nextLine();
           
           if (opcAluno < 0 || opcAluno >= d.alunos.size()) {
               System.out.println("Opção inválida.");
               return;
               }
           
           Aluno a = d.alunos.get(opcAluno);
           
           // Calcular média
           double soma = 0;
           for (int i = 0; i < a.notas.length; i++) {
               soma += a.notas[i];
               }
           
           double media = (soma / a.notas.length);
           
           System.out.println("\nMédia do aluno " + a.nome + ": " + media);
           
           // Definir situação
           String situacao;
           
           if (media >= 7.0) {
               situacao = "Aprovado";
               }
           
           else if (media >= 5.0) {
               situacao = "Recuperação";
               }
           
           else {
               situacao = "Reprovado";
               }
           
           System.out.println("Situação acadêmica: " + situacao);
           
           // Registrar também na lista de ocorrências do aluno
           a.ocorrencias.add("Situação acadêmica: " + situacao + " (média: " + media + ")");
           
           System.out.println("\nSituação registrada com sucesso!");
                     
       }
       
    
    
    
    
}
