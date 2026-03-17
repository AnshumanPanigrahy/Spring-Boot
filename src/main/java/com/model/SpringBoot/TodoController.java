package com.model.SpringBoot;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequestMapping("/todos")
public class TodoController {

    @Autowired
    private TodoService service;

    // CREATE
    @PostMapping
    public List<Todo> create(@RequestBody List<Todo> todos) {
    return todos.stream().map(service::addTodo).toList();
}

    // READ
    @GetMapping("/all")
    public List<Todo> getAll() {
        return service.getAllTodos();
    }

    // UPDATE
    @PutMapping("/{id}")
    public Todo update(@PathVariable int id, @RequestBody Todo todo) {
        return service.updateTodo(id, todo);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        return service.deleteTodo(id);
    }

    @GetMapping("/filter")
    public List<Todo> getTodos(@RequestParam(required = false) String status) {

    if (status != null) {
        return service.getByStatus(status);
    }

    return service.getAllTodos();
    }   
}
