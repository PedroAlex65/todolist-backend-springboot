package br.com.TodoList.todolist.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.*;

@Entity
@Table(name = "tarefas")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TodoListModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "nome_tarefa")
    private String name;

    //1. Para o JPA é obrigatorio ter um construtor vazio!
    public TodoListModel() {
    }

    //2. Construtor para a criação(Usar no Service)
    public TodoListModel(String name) {
        this.name = name;
    }

    //3. Get(para pegar os valores)
    public Long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    //4. Set(Para setar os valores)
    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

}
