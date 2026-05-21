package sistemaVidaAluno.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import sistemaVidaAluno.Entity.Hobbies;
import sistemaVidaAluno.Repository.HobbiesRepository;

@Service
@RequiredArgsConstructor
public class HobbiesService {

	  private final HobbiesRepository repository;

	    public Hobbies cadastrar(Hobbies hobbie) {
	        return repository.save(hobbie);
	    }

	    public List<Hobbies> listar() {
	        return repository.findAll();
	    }

	    public Hobbies buscarPorId(Long id) {
	        return repository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Hobbie não encontrado"));
	    }

	    public Hobbies atualizar(Long id, Hobbies hobbie) {
	        Hobbies hobbieExistente = buscarPorId(id);

	        hobbieExistente.setNome(hobbie.getNome());
	        hobbieExistente.setCategoria(hobbie.getCategoria());
	        hobbieExistente.setPlataforma(hobbie.getPlataforma());
	        hobbieExistente.setTempoSemanal(hobbie.getTempoSemanal());
	        hobbieExistente.setNivelHabilidade(hobbie.getNivelHabilidade());
	        hobbieExistente.setStatus(hobbie.getStatus());

	        return repository.save(hobbieExistente);
	    }

	    public void deletar(Long id) {
	        Hobbies hobbie = buscarPorId(id);
	        repository.delete(hobbie);
	    }
}