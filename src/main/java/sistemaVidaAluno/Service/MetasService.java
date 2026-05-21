package sistemaVidaAluno.Service;

import java.util.List;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import sistemaVidaAluno.Entity.Metas;
import sistemaVidaAluno.Repository.MetasRepository;

@Service
@RequiredArgsConstructor
public class MetasService {
	 private final MetasRepository repository;

	    public Metas cadastrar(Metas meta) {
	        return repository.save(meta);
	    }

	    public List<Metas> listar() {
	        return repository.findAll();
	    }

	    public Metas buscarPorId(Long id) {
	        return repository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Meta não encontrada"));
	    }

	    public Metas atualizar(Long id, Metas meta) {
	        Metas metaExistente = buscarPorId(id);

	        metaExistente.setTitulo(meta.getTitulo());
	        metaExistente.setDescricao(meta.getDescricao());
	        metaExistente.setCategoria(meta.getCategoria());
	        metaExistente.setPrazo(meta.getPrazo());
	        metaExistente.setProgresso(meta.getProgresso());
	        metaExistente.setStatus(meta.getStatus());

	        return repository.save(metaExistente);
	    }

	    public void deletar(Long id) {
	        Metas meta = buscarPorId(id);
	        repository.delete(meta);
	    }
}
