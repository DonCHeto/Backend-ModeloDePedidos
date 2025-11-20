package pe.edu.upeu.backparcialdam.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upeu.backparcialdam.model.Plato;
import pe.edu.upeu.backparcialdam.service.PlatoService;

import java.util.List;

@RestController
@RequestMapping("/api/platos")
@CrossOrigin(origins = "*")
public class PlatoController {

    @Autowired
    private PlatoService service;

    @GetMapping
    public List<Plato> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Plato> buscar(@PathVariable Long id) {
        return service.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Plato guardar(@Valid @RequestBody Plato plato) {
        plato.setId(null);
        return service.guardar(plato);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Plato> editar(@PathVariable Long id, @Valid @RequestBody Plato plato) {
        return service.buscarPorId(id).map(existing -> {
            plato.setId(id);
            return ResponseEntity.ok(service.guardar(plato));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
