package com.todolist;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Responsável por ler e salvar as tarefas em um arquivo JSON,
 * fazendo o papel que o LocalStorage teria em uma versão web.
 */
public class TarefaRepository {

    private static final String CAMINHO_ARQUIVO = "tarefas.json";

    private final Gson gson;

    public TarefaRepository() {
        // Adaptador simples para o Gson conseguir lidar com LocalDate
        this.gson = new GsonBuilder()
                .setPrettyPrinting()
                .registerTypeAdapter(LocalDate.class,
                        (com.google.gson.JsonSerializer<LocalDate>) (data, tipo, ctx) ->
                                new com.google.gson.JsonPrimitive(data.toString()))
                .registerTypeAdapter(LocalDate.class,
                        (com.google.gson.JsonDeserializer<LocalDate>) (json, tipo, ctx) ->
                                LocalDate.parse(json.getAsString()))
                .create();
    }

    public List<Tarefa> carregar() {
        Path caminho = Path.of(CAMINHO_ARQUIVO);

        if (!Files.exists(caminho)) {
            return new ArrayList<>();
        }

        try (FileReader reader = new FileReader(CAMINHO_ARQUIVO)) {
            Type tipoLista = new TypeToken<ArrayList<Tarefa>>() {}.getType();
            List<Tarefa> tarefas = gson.fromJson(reader, tipoLista);
            return tarefas != null ? tarefas : new ArrayList<>();
        } catch (IOException e) {
            System.out.println("Não foi possível ler o arquivo de tarefas: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public void salvar(List<Tarefa> tarefas) {
        try (FileWriter writer = new FileWriter(CAMINHO_ARQUIVO)) {
            gson.toJson(tarefas, writer);
        } catch (IOException e) {
            System.out.println("Não foi possível salvar o arquivo de tarefas: " + e.getMessage());
        }
    }
}
