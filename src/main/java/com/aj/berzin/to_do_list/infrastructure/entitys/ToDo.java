package com.aj.berzin.to_do_list.infrastructure.entitys;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table (name = "todos")

public class ToDo {
    @Id
    @GeneratedValue (strategy = GenerationType.AUTO)
    private Integer id;
    @NotBlank
    private String nome;
    @NotBlank
    private String descricao;
    private boolean relizado;
    private int prioridade;

}
