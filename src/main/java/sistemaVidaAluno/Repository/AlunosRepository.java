package sistemaVidaAluno.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sistemaVidaAluno.Entity.Alunos;	    

public interface AlunosRepository extends JpaRepository<Alunos, Long>{
}