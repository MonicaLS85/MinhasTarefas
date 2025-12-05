package com.minhastarefas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.minhastarefas.model.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
}



