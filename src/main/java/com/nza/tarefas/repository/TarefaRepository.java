package com.nza.tarefas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nza.tarefas.model.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {

}
