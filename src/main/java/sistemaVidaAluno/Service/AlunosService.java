package sistemaVidaAluno.Service;

import java.util.List;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import sistemaVidaAluno.Entity.Alunos;
import sistemaVidaAluno.Repository.AlunosRepository;

@Service
@RequiredArgsConstructor
public class AlunosService {
	
	    private final AlunosRepository repository;

	    public Alunos cadastrar(Alunos aluno) {
	        return repository.save(aluno);
	    }

	    public List<Alunos> listar() {
	        return repository.findAll();
	    }

	    public Alunos buscarPorId(Long id) {
	        return repository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Aluno não encontrado"));
	    }

	    public Alunos atualizar(Long id, Alunos aluno) {

	        Alunos alunoExistente = buscarPorId(id);

	        alunoExistente.setNome(aluno.getNome());
	        alunoExistente.setIdade(aluno.getIdade());
	        alunoExistente.setEmail(aluno.getEmail());
	        alunoExistente.setTelefone(aluno.getTelefone());
	        alunoExistente.setTurma(aluno.getTurma());
	        alunoExistente.setStatus(aluno.getStatus());

	        return repository.save(alunoExistente);
	    }

	    public void deletar(Long id) {
	        Alunos aluno = buscarPorId(id);

	        repository.delete(aluno);
	    }
	}