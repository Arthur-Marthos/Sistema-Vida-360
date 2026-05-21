package sistemaVidaAluno.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sistemaVidaAluno.Entity.Tarefas;

public interface TarefasRepository extends JpaRepository<Tarefas, Long>{

}
