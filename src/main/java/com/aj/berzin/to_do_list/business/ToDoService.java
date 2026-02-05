package com.aj.berzin.to_do_list.business;

import com.aj.berzin.to_do_list.infrastructure.entitys.ToDo;
import com.aj.berzin.to_do_list.infrastructure.repository.ToDoRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ToDoService {

private final ToDoRepository repository;

    public ToDoService (ToDoRepository repository) {
        this.repository = repository;
    }

    public List<ToDo> create (ToDo todo) {
        repository.save (todo);
        return list();
    }

    public List<ToDo> list() {
        Sort sort = Sort.by("prioridade").descending().and(
                Sort.by("nome").ascending());
        return repository.findAll(sort);
    }

    public List<ToDo> update (ToDo todo) {
        repository.save(todo);
        return list();

    }

    public List<ToDo> delete (Integer id) {
        repository.deleteById(id);
        return list();

    }
}
