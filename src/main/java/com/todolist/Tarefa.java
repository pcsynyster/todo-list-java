package com.todolist;

import java.time.LocalDate;

/**
 * Representa uma tarefa da lista de afazeres.
 */
public class Tarefa {

    private int id;
    private String descricao;
    private boolean concluida;
    private LocalDate criadaEm;

    public Tarefa(int id, String descricao) {
        this.id = id;
        this.descricao = descricao;
        this.concluida = false;
        this.criadaEm = LocalDate.now();
    }

    public int getId() {
        return id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public boolean isConcluida() {
        return concluida;
    }

    public void setConcluida(boolean concluida) {
        this.concluida = concluida;
    }

    public LocalDate getCriadaEm() {
        return criadaEm;
    }

    @Override
    public String toString() {
        String status = concluida ? "[X]" : "[ ]";
        return String.format("%s #%d - %s (criada em %s)", status, id, descricao, criadaEm);
    }
}
