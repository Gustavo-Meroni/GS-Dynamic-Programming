package br.com.plataformaUpskillingReskilling.module;

import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        
        String cpf = JOptionPane.showInputDialog("Digite o CPF do trabalhador:");
        String nome = JOptionPane.showInputDialog("Digite o nome do trabalhador:");
        
        Trabalhador t1 = new Trabalhador(1, cpf, nome, "email@teste.com", "12345", "TI", "IA");
        t1.adicionarHabilidade("Lógica de Programação");

        System.out.println("\n>>> TESTE 1: LISTA LIGADA (Módulos do Curso) <<<");
        Curso cursoJava = new Curso(1, "Java Avançado", "Curso de Backend", "Avançado", 40);
        
        Modulo m1 = new Modulo(1, "Introdução e Setup", "Vídeo", "Configurando Eclipse");
        Modulo m2 = new Modulo(2, "Estrutura de Dados", "Texto", "Listas e Pilhas");
        Modulo m3 = new Modulo(3, "Spring Boot", "Prática", "Criando API");
        
        cursoJava.adicionarModulo(m1);
        cursoJava.adicionarModulo(m2);
        cursoJava.adicionarModulo(m3);
        
        System.out.println("Módulos encadeados no curso:");
        System.out.println(cursoJava.listarModulos());

        System.out.println("\n>>> TESTE 2: PILHA (Histórico do Trabalhador) <<<");
        t1.acessarRecurso("Página Inicial");
        t1.acessarRecurso("Curso de Java");
        t1.acessarRecurso("Módulo de Estrutura de Dados");
        
        System.out.println("Última ação realizada: " + t1.verUltimaAcao());
        
        System.out.println("Desfazendo ação (Voltar): " + t1.desfazerUltimaAcao());
        System.out.println("Página atual agora: " + t1.verUltimaAcao());

        System.out.println("\n>>> TESTE 3: FILA (Dúvidas para o Instrutor) <<<");
        Instrutor instrutor = new Instrutor(100, "999.999.999-99", "Prof. Roberto", "prof@fiap.com.br", "123", "Java");
        
        instrutor.receberDuvida("Aluno 1: Como instala o JDK?");
        instrutor.receberDuvida("Aluno 2: O que é um Array?");
        instrutor.receberDuvida("Aluno 3: Explique Big O de novo?");
        
        System.out.println("Instrutor vai responder...");
        instrutor.responderDuvida(); 
        instrutor.responderDuvida(); 

        System.out.println("\n>>> TESTE 4: ARRAY DINÂMICO (Trilha de Aprendizagem) <<<");
        TrilhaAprendizagem trilha = new TrilhaAprendizagem(50, "Trilha Fullstack");
        
        Curso c1 = new Curso(10, "HTML/CSS", "Front", "Básico", 10);
        Curso c2 = new Curso(11, "Javascript", "Front", "Intermediário", 20);
        Curso c3 = new Curso(12, "React", "Front", "Avançado", 30);
        
        System.out.println("Adicionando Curso 1...");
        trilha.adicionarCurso(c1);
        System.out.println("Adicionando Curso 2...");
        trilha.adicionarCurso(c2);
        System.out.println("Adicionando Curso 3 (Vai forçar redimensionamento)...");
        trilha.adicionarCurso(c3);
        
        System.out.println("\nCursos na Trilha:");
        System.out.println(trilha.listarCursosNaTrilha());
        
        JOptionPane.showMessageDialog(null, "Testes de Estrutura de Dados finalizados!\nConfira o Console do Eclipse.");
    }
}