package com.minhastarefas.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.minhastarefas.model.Tarefa;
import com.minhastarefas.repository.TarefaRepository;

import java.util.List;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    @Autowired
    private TarefaRepository tarefaRepository;

    // Criar tarefa
    @PostMapping
    public Tarefa criarTarefa(@RequestBody Tarefa tarefa) {
        return tarefaRepository.save(tarefa);
    }

    // Listar todas
    @GetMapping
    public List<Tarefa> listarTarefas() {
        return tarefaRepository.findAll();
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public Tarefa buscarPorId(@PathVariable Long id) {
        return tarefaRepository.findById(id).orElse(null);
    }

    // Atualizar tarefa
    @PutMapping("/{id}")
    public Tarefa atualizarTarefa(@PathVariable Long id, @RequestBody Tarefa dadosAtualizados) {

        return tarefaRepository.findById(id).map(tarefa -> {
            tarefa.setNome(dadosAtualizados.getNome());
            tarefa.setDataEntrega(dadosAtualizados.getDataEntrega());
            tarefa.setResponsavel(dadosAtualizados.getResponsavel());

            return tarefaRepository.save(tarefa);
        }).orElse(null);
    }

    // Deletar tarefa
    @DeleteMapping("/{id}")
    public String deletarTarefa(@PathVariable Long id) {
        tarefaRepository.deleteById(id);
        return "Tarefa removida com sucesso!";
    }
}
