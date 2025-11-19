package br.com.TodoList.todolist.repository;

import br.com.TodoList.todolist.model.TodoListModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TodoListRepository extends JpaRepository<TodoListModel, Long> {
    Optional<TodoListModel> findTopByOrderByIdDesc();
}
