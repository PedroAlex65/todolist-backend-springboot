package br.com.TodoList.todolist.service;

import br.com.TodoList.todolist.model.TodoListModel;
import org.springframework.stereotype.Service;
import br.com.TodoList.todolist.repository.TodoListRepository;

import java.util.List;
import java.util.Optional;

@Service

public class TodoListService {
    private final TodoListRepository todoListRepositoryrepository;

    public TodoListService(TodoListRepository todoListRepositoryrepository) {
        this.todoListRepositoryrepository = todoListRepositoryrepository;
    }

    //1. Método para adicionar a tarefa.
    public void addTask(String task) {
        if (task == null || task.trim().isEmpty()) {
            return;
        }
        TodoListModel todoListModel = new TodoListModel(task);
        todoListRepositoryrepository.save(todoListModel);
    }

    //2. Método para excluir o ultimo
    public void deleteTask() {
        Optional<TodoListModel> taskOptional = todoListRepositoryrepository.findTopByOrderByIdDesc();
        if (taskOptional.isPresent()) {
            TodoListModel todoListModel = taskOptional.get();
            todoListRepositoryrepository.delete(todoListModel);
        }
    }

    //3. Método para Pegar a lista de tarefas
    public List<TodoListModel> searchTask() {
        return todoListRepositoryrepository.findAll();
    }

}
