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
public class Colaborador {
    
    public String nome;
    public String cpf;
    public String genero;
    public int idade;
    public String cargo;
    public double salario;
    
    public String escala;
    
    public List<String> registroDePonto = new ArrayList<>();
    
    public boolean suspenso = false;
    public int diasSuspensao = 0;
    public String dataSuspensao = "";
    public List<String> fichaDisciplinar = new ArrayList<>();
    
    
    //Metodos:
    
    void verificarEscalaDeTrabalho(){
        
        System.out.println("<<<>>> VERIFICAR ESCALA DE TRABALHO <<<>>>");
        
        if (escala == null || escala.isEmpty()) {
            System.out.println("Nenhuma escala definida para este colaborador.");
            return;
            }
        
        System.out.println("Escala atual do colaborador " + nome + ": " + escala);
                
    }
    
    void baterPonto(){
        
        Scanner teclado = new Scanner(System.in);
        
        System.out.println("<<<>>> BATER PONTO <<<>>>");
        
        System.out.println("Digite a data (DD/MM/AAAA): ");
        String data = teclado.nextLine();
        
        System.out.println("Digite o horário (HH:MM): ");
        String horario = teclado.nextLine();
        
        // Criando o registro de ponto
        String registro = "Data: " + data + " - Horário: " + horario;
        
        // Salvando na lista
        registroDePonto.add(registro);
        
        System.out.println("Ponto registrado com sucesso!");
        
    }
    
    
    
}
