package sistemaVidaAluno.Service;

import java.util.List;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import sistemaVidaAluno.Entity.Conquistas;
import sistemaVidaAluno.Repository.ConquistasRepository;

@Service
@RequiredArgsConstructor
public class ConquistasService {
	private final ConquistasRepository repository;

    public Conquistas cadastrar(Conquistas conquista) {
        return repository.save(conquista);
    }

    public List<Conquistas> listar() {
        return repository.findAll();
    }

    public Conquistas buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Conquista não encontrada"));
    }

    public Conquistas atualizar(Long id, Conquistas conquista) {
        Conquistas conquistaExistente = buscarPorId(id);

        conquistaExistente.setTitulo(conquista.getTitulo());
        conquistaExistente.setDescricao(conquista.getDescricao());
        conquistaExistente.setDataConquista(conquista.getDataConquista());
        conquistaExistente.setCategoria(conquista.getCategoria());
        conquistaExistente.setPontuacao(conquista.getPontuacao());
        conquistaExistente.setNivel(conquista.getNivel());

        return repository.save(conquistaExistente);
    }

    public void deletar(Long id) {
        Conquistas conquista = buscarPorId(id);
        repository.delete(conquista);
    }
}