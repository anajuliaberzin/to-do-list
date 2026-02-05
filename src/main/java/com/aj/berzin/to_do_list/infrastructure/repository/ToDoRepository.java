package com.aj.berzin.to_do_list.infrastructure.repository;

import com.aj.berzin.to_do_list.infrastructure.entitys.ToDo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ToDoRepository extends JpaRepository <ToDo, Integer> {
    List<ToDo> id(Integer id);
}
