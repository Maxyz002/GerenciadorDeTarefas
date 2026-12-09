package GerenciadorDeTarefas.app;

import java.util.Scanner;
import GerenciadorDeTarefas.service.GerenciarTarefas;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        GerenciarTarefas gerenciarTarefas = new GerenciarTarefas(scanner);
        int opcao;

        do{
            System.out.println("============GERENCIADOR DE TAREFAS============");
            System.out.println("1 - Cadastrar Tarefas");
            System.out.println("2 -  Listar Tarefas");
            System.out.println("3 - Editar Tarefas");
            System.out.println("4 - Excluir Tarefas");
            System.out.println("5 - Concluir Tarefa");
            System.out.println("0 -  Sair");
            System.out.println("===============================================");
            System.out.println("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch(opcao){
                case 1:
                    gerenciarTarefas.cadastrarTarefas();
                    break;
                case 2:
                    System.out.println("Listagem de tarefas");
                    break;
                case 3:
                    System.out.println("Editar as tarefas");
                    break;
                case 4:
                    System.out.println("Excluir tarefas");
                    break;
                case 5:
                    System.out.println("Concluir tarefas");
                    break;
                case 0:
                    System.out.println("Encerrando...");
                    break;
                default:
                    System.out.println("Opção Inválida!");
            }
        } while(opcao != 0);
    }
}
