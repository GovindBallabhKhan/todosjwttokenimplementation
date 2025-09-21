package com.javatechnology.springboot.todos.repository;

import com.javatechnology.springboot.todos.entity.ToDo;
import com.javatechnology.springboot.todos.entity.User;
import com.javatechnology.springboot.todos.request.TodoRequest;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TodoRepository extends CrudRepository<ToDo,Long> {

    List<ToDo> findByOwner(User owner);

    Optional<ToDo> findByIdAndOwner(Long id,User owner);
}
