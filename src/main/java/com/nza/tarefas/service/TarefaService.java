package com.nza.tarefas.service;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.nza.tarefas.enums.StatusTarefa;
import com.nza.tarefas.model.Tarefa;
import com.nza.tarefas.repository.TarefaRepository;

@Service
public class TarefaService {
    private final TarefaRepository tr;

    public TarefaService(TarefaRepository tr){
        this.tr = tr;
    }

    public List<Tarefa> listarTarefas(){
        return tr.findAll();
    }

    public Tarefa criarTarefa(Tarefa tarefa){
        return tr.save(tarefa);
    }

    public Optional<Tarefa> buscarPorId(Long id){
        return tr.findById(id);
    }

    public Tarefa atualizarStatus(Long id, StatusTarefa st){
        Tarefa t = tr.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tarefa não encontrada."));

        t.setStatus(st);
        return tr.save(t);
    }

    public Tarefa alterarTitulo(Long id, String titulo){
        Tarefa t = buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada"));

        t.setTitulo(titulo);
        return tr.save(t);
    }

    public void deletarTarefa(Long id){
        tr.deleteById(id);
    }
}
