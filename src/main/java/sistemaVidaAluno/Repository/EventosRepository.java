package sistemaVidaAluno.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sistemaVidaAluno.Entity.Eventos;

public interface EventosRepository extends JpaRepository<Eventos, Long> {
}