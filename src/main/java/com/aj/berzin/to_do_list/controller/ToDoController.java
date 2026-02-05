package com.aj.berzin.to_do_list.controller;

import com.aj.berzin.to_do_list.business.ToDoService;
import com.aj.berzin.to_do_list.infrastructure.entitys.ToDo;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("/todos")
public class ToDoController {

    private final ToDoService todoService;

    public ToDoController(ToDoService todoService) {
        this.todoService = todoService;
    }

    @PostMapping
    List <ToDo> create (@RequestBody @Valid ToDo todo) {
        return todoService.create(todo);

    }

    @GetMapping
    List <ToDo> list () {
        return todoService.list();

    }

    @PutMapping
    List <ToDo> update (@RequestBody ToDo todo) {
        return todoService.update(todo);

    }

    @DeleteMapping("{id}")
    List <ToDo> delete (@PathVariable Integer id) {
        return todoService.delete(id);

    }
}
