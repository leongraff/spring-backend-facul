package com.tarefa.controller;
import java.util.Map; 
import java.util.List;
import java.time.LocalDate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.tarefa.model.Tarefa;
import com.tarefa.repository.TarefaRepository;
import org.springframework.web.bind.annotation.PatchMapping;

@RestController
@RequestMapping("/api/tarefas")
public class TarefaController {
    
    @Autowired
    private TarefaRepository tarefaRepository;
    
    @GetMapping("/listAll")
    public List<Tarefa> getAllTarefas() {
        System.out.println("Buscando todas as tarefas...");
        return tarefaRepository.findAll();
    }
    
    @GetMapping("/getTarefa/{id}")
    public ResponseEntity<Tarefa> getTarefaById(@PathVariable Long id) {
        var tarefaOptional = tarefaRepository.findById(id);
        if (tarefaOptional.isPresent()) {
            return ResponseEntity.ok(tarefaOptional.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PostMapping("/criarTarefa")
    public Tarefa createTarefa(@RequestBody Tarefa tarefa) {
        return tarefaRepository.save(tarefa);
    }
    
    @PatchMapping("/atualizarTarefa/{id}")
    public ResponseEntity<Tarefa> updateTarefa(@PathVariable Long id, @RequestBody Map<String, Object> updates) {
        var tarefaOptional = tarefaRepository.findById(id);
        if (tarefaOptional.isPresent()) {
            Tarefa tarefa = tarefaOptional.get();
            
            if (updates.containsKey("nome")) {
                tarefa.setNome((String) updates.get("nome"));
            }
            if (updates.containsKey("dataEntrega")) {
                tarefa.setDataEntrega(LocalDate.parse((String) updates.get("dataEntrega")));
            }
            if (updates.containsKey("responsavel")) {
                tarefa.setResponsavel((String) updates.get("responsavel"));
            }
            
            Tarefa tarefaSalva = tarefaRepository.save(tarefa);
            return ResponseEntity.ok(tarefaSalva);
        }
        return ResponseEntity.notFound().build();
    }
    @DeleteMapping("/deletarTarefa/{id}")
    public ResponseEntity<String> deleteTarefa(@PathVariable Long id) {
        var tarefaOptional = tarefaRepository.findById(id);
        if (tarefaOptional.isPresent()) {
            tarefaRepository.delete(tarefaOptional.get());
            return ResponseEntity.ok("tarefa " + id + " deletada com sucesso");
        }
        return ResponseEntity.status(404).body("tarefa " + id + " não encontrada");
    }
    
}