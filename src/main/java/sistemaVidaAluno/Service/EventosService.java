package sistemaVidaAluno.Service;

import java.util.List;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import sistemaVidaAluno.Entity.Eventos;
import sistemaVidaAluno.Repository.EventosRepository;

@Service
@RequiredArgsConstructor
public class EventosService {
	   private final EventosRepository repository;

	    public Eventos cadastrar(Eventos evento) {
	        return repository.save(evento);
	    }

	    public List<Eventos> listar() {
	        return repository.findAll();
	    }

	    public Eventos buscarPorId(Long id) {
	        return repository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Evento não encontrado"));
	    }

	    public Eventos atualizar(Long id, Eventos evento) {
	        Eventos eventoExistente = buscarPorId(id);

	        eventoExistente.setNome(evento.getNome());
	        eventoExistente.setDescricao(evento.getDescricao());
	        eventoExistente.setLocal(evento.getLocal());
	        eventoExistente.setData(evento.getData());
	        eventoExistente.setHorario(evento.getHorario());
	        eventoExistente.setTipo(evento.getTipo());

	        return repository.save(eventoExistente);
	    }

	    public void deletar(Long id) {
	        Eventos evento = buscarPorId(id);
	        repository.delete(evento);
	    }
}