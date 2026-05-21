package sistemaVidaAluno.Service;

import java.util.List;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import sistemaVidaAluno.Entity.Cursos;
import sistemaVidaAluno.Repository.CursosRepository;

@Service
@RequiredArgsConstructor
public class CursosService {

    private final CursosRepository repository;

    public Cursos cadastrar(Cursos curso) {
        return repository.save(curso);
    }

    public List<Cursos> listar() {
        return repository.findAll();
    }

    public Cursos buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso não encontrado"));
    }

    public Cursos atualizar(Long id, Cursos curso) {
        Cursos cursoExistente = buscarPorId(id);

        cursoExistente.setNome(curso.getNome());
        cursoExistente.setInstituicao(curso.getInstituicao());
        cursoExistente.setCargaHoraria(curso.getCargaHoraria());
        cursoExistente.setArea(curso.getArea());
        cursoExistente.setNivel(curso.getNivel());
        cursoExistente.setStatus(curso.getStatus());

        return repository.save(cursoExistente);
    }

    public void deletar(Long id) {
        Cursos curso = buscarPorId(id);
        repository.delete(curso);
    }
}
