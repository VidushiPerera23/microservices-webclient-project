package com.todo.todoservice.models;

import lombok.*;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class Todo {
    private int id;
    private String title;
    private boolean completed;
}
