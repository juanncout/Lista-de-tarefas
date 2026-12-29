package com.nza.tarefas.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nza.tarefas.enums.StatusTarefa;
import com.nza.tarefas.model.Tarefa;
import com.nza.tarefas.service.TarefaService;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {
    private final TarefaService ts;

    public TarefaController(TarefaService ts){
        this.ts = ts;
    }

    @GetMapping
    public List<Tarefa> listarTarefas() {
        return ts.listarTarefas();
    }

    @GetMapping("/{id}")
    public Optional<Tarefa> buscarTarefa(@PathVariable Long id) {
        return ts.buscarPorId(id);
    }
    

    @PostMapping
    public Tarefa criarTarefa(@RequestBody Tarefa t) {
        return ts.criarTarefa(t);
    }

    @PutMapping("/{id}/status")
    public Tarefa atualizarStatus(@PathVariable Long id, @RequestParam StatusTarefa status) {
        return ts.atualizarStatus(id, status);
    }

    @PutMapping("/{id}/titulo")
    public Tarefa atualizarTitulo(@PathVariable Long id, @RequestParam String titulo) {
        return ts.alterarTitulo(id, titulo);
    }

    @DeleteMapping("/{id}")
    public void deletarTarefa(@PathVariable Long id){
        ts.deletarTarefa(id);
    }
    
}
