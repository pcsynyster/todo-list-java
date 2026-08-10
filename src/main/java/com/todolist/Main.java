package com.todolist;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final TarefaService service = new TarefaService(new TarefaRepository());

    public static void main(String[] args) {
        boolean rodando = true;

        while (rodando) {
            exibirMenu();
            String opcao = scanner.nextLine().trim();

            switch (opcao) {
                case "1" -> criarTarefa();
                case "2" -> listarTarefas(service.listarTodas(), "Todas as tarefas");
                case "3" -> listarTarefas(service.listarPendentes(), "Tarefas pendentes");
                case "4" -> listarTarefas(service.listarConcluidas(), "Tarefas concluídas");
                case "5" -> concluirTarefa();
                case "6" -> editarTarefa();
                case "7" -> excluirTarefa();
                case "0" -> {
                    rodando = false;
                    System.out.println("Até mais!");
                }
                default -> System.out.println("Opção inválida. Tente novamente.");
            }
        }

        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n===== TO-DO LIST =====");
        System.out.println("1 - Adicionar tarefa");
        System.out.println("2 - Listar todas");
        System.out.println("3 - Listar pendentes");
        System.out.println("4 - Listar concluídas");
        System.out.println("5 - Marcar como concluída");
        System.out.println("6 - Editar descrição");
        System.out.println("7 - Excluir tarefa");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static void criarTarefa() {
        System.out.print("Descrição da tarefa: ");
        String descricao = scanner.nextLine().trim();

        if (descricao.isEmpty()) {
            System.out.println("A descrição não pode ficar vazia.");
            return;
        }

        Tarefa tarefa = service.criar(descricao);
        System.out.println("Tarefa criada: " + tarefa);
    }

    private static void listarTarefas(List<Tarefa> tarefas, String titulo) {
        System.out.println("\n-- " + titulo + " --");

        if (tarefas.isEmpty()) {
            System.out.println("Nenhuma tarefa encontrada.");
            return;
        }

        for (Tarefa tarefa : tarefas) {
            System.out.println(tarefa);
        }
    }

    private static void concluirTarefa() {
        int id = lerId();
        if (service.marcarComoConcluida(id)) {
            System.out.println("Tarefa marcada como concluída.");
        } else {
            System.out.println("Tarefa não encontrada.");
        }
    }

    private static void editarTarefa() {
        int id = lerId();
        System.out.print("Nova descrição: ");
        String novaDescricao = scanner.nextLine().trim();

        if (service.editarDescricao(id, novaDescricao)) {
            System.out.println("Tarefa atualizada.");
        } else {
            System.out.println("Tarefa não encontrada.");
        }
    }

    private static void excluirTarefa() {
        int id = lerId();
        if (service.excluir(id)) {
            System.out.println("Tarefa excluída.");
        } else {
            System.out.println("Tarefa não encontrada.");
        }
    }

    private static int lerId() {
        System.out.print("ID da tarefa: ");
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
