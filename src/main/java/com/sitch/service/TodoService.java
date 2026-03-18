package com.sitch.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.sitch.model.Todo ;
import com.sitch.repository.TodoRepository ;

import java.util.List;

@Service
public class TodoService {
    @Autowired
    private TodoRepository todoRepository ;
    public List<Todo> getAll(){
        return todoRepository.findAll() ;
    }
    public void save(Todo todo){
        todoRepository.save(todo) ;
    }
    public void delete(Long id){
        todoRepository.deleteById(id) ;
    }
}
