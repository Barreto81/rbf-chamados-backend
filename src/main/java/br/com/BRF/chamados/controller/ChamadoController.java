package br.com.BRF.chamados.controller;

import br.com.BRF.chamados.model.Chamado;
import br.com.BRF.chamados.repository.ChamadoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/chamados")
public class ChamadoController {

    private final ChamadoRepository repository;

    public ChamadoController(ChamadoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Chamado> list() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Chamado> get(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Chamado> create(@RequestBody Chamado chamado) {
        Chamado saved = repository.save(chamado);
        return ResponseEntity.created(URI.create("/api/chamados/" + saved.getId())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Chamado> update(@PathVariable Long id, @RequestBody Chamado novo) {
        return repository.findById(id).map(existing -> {
            existing.setTitulo(novo.getTitulo());
            existing.setDescricao(novo.getDescricao());
            existing.setStatus(novo.getStatus());
            return ResponseEntity.ok(repository.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
