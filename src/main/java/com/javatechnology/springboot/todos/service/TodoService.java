package com.javatechnology.springboot.todos.service;

import com.javatechnology.springboot.todos.request.TodoRequest;
import com.javatechnology.springboot.todos.response.TodoResponse;

import java.util.List;

public interface TodoService {

    TodoResponse createTodo(TodoRequest todoRequest);

    List<TodoResponse> getAllTodos();

    TodoResponse toggleTodoCompletion(long id);

    void deleteTodo(long id);
}
