package com.todolist;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Contém as regras de negócio: criar, listar, atualizar, excluir e filtrar tarefas.
 * Mantém a lista em memória sincronizada com o repositório (arquivo JSON).
 */
public class TarefaService {

    private final TarefaRepository repository;
    private List<Tarefa> tarefas;
    private int proximoId;

    public TarefaService(TarefaRepository repository) {
        this.repository = repository;
        this.tarefas = repository.carregar();
        this.proximoId = calcularProximoId();
    }

    private int calcularProximoId() {
        return tarefas.stream()
                .mapToInt(Tarefa::getId)
                .max()
                .orElse(0) + 1;
    }

    public Tarefa criar(String descricao) {
        Tarefa tarefa = new Tarefa(proximoId++, descricao);
        tarefas.add(tarefa);
        repository.salvar(tarefas);
        return tarefa;
    }

    public List<Tarefa> listarTodas() {
        return tarefas;
    }

    public List<Tarefa> listarPendentes() {
        return tarefas.stream()
                .filter(t -> !t.isConcluida())
                .collect(Collectors.toList());
    }

    public List<Tarefa> listarConcluidas() {
        return tarefas.stream()
                .filter(Tarefa::isConcluida)
                .collect(Collectors.toList());
    }

    public boolean marcarComoConcluida(int id) {
        for (Tarefa tarefa : tarefas) {
            if (tarefa.getId() == id) {
                tarefa.setConcluida(true);
                repository.salvar(tarefas);
                return true;
            }
        }
        return false;
    }

    public boolean editarDescricao(int id, String novaDescricao) {
        for (Tarefa tarefa : tarefas) {
            if (tarefa.getId() == id) {
                tarefa.setDescricao(novaDescricao);
                repository.salvar(tarefas);
                return true;
            }
        }
        return false;
    }

    public boolean excluir(int id) {
        boolean removida = tarefas.removeIf(t -> t.getId() == id);
        if (removida) {
            repository.salvar(tarefas);
        }
        return removida;
    }
}
