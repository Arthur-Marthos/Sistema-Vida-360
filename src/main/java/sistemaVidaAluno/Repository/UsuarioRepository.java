package sistemaVidaAluno.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sistemaVidaAluno.Entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long>{

	Usuario findByEmail(String email);
}