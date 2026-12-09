package GerenciadorDeTarefas.service;

import GerenciadorDeTarefas.Model.Prioridade;
import GerenciadorDeTarefas.Model.Tarefa;

import java.util.Scanner;

public class GerenciarTarefas {
    private static int proximoId = 1;
    private final Scanner sc;

    public GerenciarTarefas(Scanner sc) {
        this.sc = sc;
    }

    public void cadastrarTarefas(){


        System.out.println("======================CADASTRO========================");
        System.out.println();
        System.out.println("Qual é o nome da tarefa: ");
        String titulo = sc.nextLine();
        System.out.println("Crie uma descrição da tarefa: ");
        String descricao = sc.nextLine();
        System.out.println();
        System.out.println("-------------------PRIORIDADE----------------------");
        System.out.println("Escolha a prioridade da tarefa: ");
        System.out.println("1 - Prioridade baixa");
        System.out.println("2 - Prioridade média");
        System.out.println("3 - Prioridade alta");

        int escolher = sc.nextInt();
        sc.nextLine();
        Prioridade prioridade = escolherPrioridade(escolher);

        while (prioridade == null){
            System.out.println("Opção inválida! Escolha entre 1 e 3: ");
            escolher = sc.nextInt();
            sc.nextLine();
            prioridade = escolherPrioridade(escolher);
        }

        int idAtual = proximoId++;

        Tarefa tarefa = new Tarefa(idAtual, titulo, descricao, prioridade);
        System.out.println();
        System.out.println("ID: " + tarefa.getId());
        System.out.println("Título: " + tarefa.getTitulo());
        System.out.println("Descrição: " + tarefa.getDescricao());
        System.out.println("Prioridade: " + tarefa.getPrioridade());
        System.out.println("Status: " + tarefa.getStatus());
        System.out.println();
        System.out.println("----------------------------------------------------");
        System.out.println();
        System.out.println("=======================================================");
    }
    public static Prioridade escolherPrioridade(int escolher) {
        return switch (escolher) {
            case 1 -> Prioridade.BAIXA;
            case 2 -> Prioridade.MEDIA;
            case 3 -> Prioridade.ALTA;
            default -> null;
        };
    }
}
