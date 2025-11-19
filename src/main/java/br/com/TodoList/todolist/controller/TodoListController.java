package br.com.TodoList.todolist.controller;

import br.com.TodoList.todolist.model.TodoListModel;
import com.fasterxml.jackson.annotation.JsonInclude;
import org.springframework.web.bind.annotation.*;
import br.com.TodoList.todolist.service.TodoListService;

import java.util.List;

@RestController
@RequestMapping("/tarefas")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TodoListController {
    //1. Injetar a dependencia
    private final TodoListService todoListService;

    public TodoListController(TodoListService todoListService) {
        this.todoListService = todoListService;
    }

    //2. Criar o método Posting
    @PostMapping
    public void postTask(@RequestBody String task) {
        this.todoListService.addTask(task);
    }

    @GetMapping
    public List<TodoListModel> getTask() {
        return this.todoListService.searchTask();
    }

    @DeleteMapping
    public void deleteTask() {
        this.todoListService.deleteTask();
    }
}
