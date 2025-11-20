package pe.edu.upeu.backparcialdam.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.edu.upeu.backparcialdam.model.Plato;

import java.util.Optional;

@Repository
public interface PlatoRepository extends JpaRepository<Plato, Long> {

}
