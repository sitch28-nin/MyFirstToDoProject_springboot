package com.sitch.controller;

import com.sitch.repository.TodoRepository;
import org.springframework.ui.Model ;
import com.sitch.model.Todo ;
import com.sitch.service.TodoService ;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class TodoController {
    @Autowired
    private TodoService todoService ;

    @GetMapping("/")
    public String index(Model model){
        model.addAttribute("todos" , todoService.getAll()) ;
        model.addAttribute("newTodo" , new Todo()) ;
        return "index" ;
    }
    @PostMapping("/add")
    public String add(@ModelAttribute Todo newtodo){
        todoService.save(newtodo);
        return "redirect:/" ;
    }
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        todoService.delete(id);
        return "redirect:/" ;
    }

}
