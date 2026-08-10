# To-Do List (Java)

Aplicação de linha de comando para gerenciar tarefas, com persistência em arquivo JSON. Projeto de portfólio focado em praticar CRUD, coleções e organização em camadas (model / repository / service) em Java.

## Funcionalidades

- Adicionar tarefa
- Listar todas as tarefas
- Filtrar por pendentes / concluídas
- Marcar tarefa como concluída
- Editar a descrição de uma tarefa
- Excluir tarefa
- Persistência automática em `tarefas.json` (os dados não se perdem ao fechar o programa)

## Tecnologias

- Java 17
- Maven
- Gson (serialização/desserialização de JSON)

## Estrutura do projeto

```
src/main/java/com/todolist/
├── Main.java              # Menu do console e interação com o usuário
├── Tarefa.java             # Classe modelo (id, descrição, status, data de criação)
├── TarefaRepository.java   # Leitura e escrita do arquivo JSON
└── TarefaService.java      # Regras de negócio: CRUD e filtros
```

## Como rodar

Pré-requisitos: Java 17+ e Maven instalados.

```bash
# Compilar e executar
mvn compile exec:java

# Ou gerar um .jar executável
mvn package
java -jar target/todo-list-java.jar
```

Ao rodar, o arquivo `tarefas.json` é criado automaticamente na primeira vez que você adicionar uma tarefa.

## Próximos passos (evolução planejada)

- [ ] Versão com interface gráfica em JavaFX
- [ ] Trocar a persistência em JSON por banco de dados (SQLite)
