package pe.edu.upeu.backparcialdam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.upeu.backparcialdam.model.Plato;
import pe.edu.upeu.backparcialdam.repository.PlatoRepository;

import java.util.List;
import java.util.Optional;

@Service
public class PlatoService {

    @Autowired
    private PlatoRepository repository;

    public List<Plato> listar() {
        return repository.findAll();
    }

    public Plato guardar(Plato plato) {
        return repository.save(plato);
    }

    public Optional<Plato> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
