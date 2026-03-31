package com.todo.todoservice.service;

import com.todo.todoservice.models.Todo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {

    public List<Todo> getTodos(){
        return List.of(
                new Todo(1,"Learn Spring Boot",true),
                new Todo(2,"learn Webclient",false)
        );
    }
}
