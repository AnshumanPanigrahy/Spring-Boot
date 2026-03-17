package com.model.SpringBoot;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;


@Service
public class TodoService {

    private final List<Todo> todoList = new ArrayList<>();
    private int idCounter = 1;

   
    public Todo addTodo(Todo todo) {
        todo.setId(idCounter++);
        todoList.add(todo);
        return todo;
    }

    
    public List<Todo> getAllTodos() {
        return todoList;
    }

  
    public Todo updateTodo(int id, Todo updatedTodo) {
        for (Todo t : todoList) {
            if (t.getId() == id) {
                t.setTitle(updatedTodo.getTitle());
                t.setStatus(updatedTodo.getStatus());
                return t;
            }
        }
        return null;
    }

    
    public String deleteTodo(int id) {
        todoList.removeIf(t -> t.getId() == id);
        return "Deleted Successfully";
    }

    public List<Todo> getByStatus(String status) {
    List<Todo> result = new ArrayList<>();

    for (Todo t : todoList) {
        if (t.getStatus().equalsIgnoreCase(status)) {
            result.add(t);
        }
    }

    return result;
    }
}