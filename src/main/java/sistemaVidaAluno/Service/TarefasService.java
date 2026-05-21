package sistemaVidaAluno.Service;

import java.util.List;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import sistemaVidaAluno.Entity.Tarefas;
import sistemaVidaAluno.Repository.TarefasRepository;

@Service
@RequiredArgsConstructor
public class TarefasService {
	private final TarefasRepository repository;

    public Tarefas cadastrar(Tarefas tarefa) {
        return repository.save(tarefa);
    }

    public List<Tarefas> listar() {
        return repository.findAll();
    }

    public Tarefas buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada"));
    }

    public Tarefas atualizar(Long id, Tarefas tarefa) {
        Tarefas tarefaExistente = buscarPorId(id);

        tarefaExistente.setTitulo(tarefa.getTitulo());
        tarefaExistente.setDescricao(tarefa.getDescricao());
        tarefaExistente.setMateria(tarefa.getMateria());
        tarefaExistente.setDataEntrega(tarefa.getDataEntrega());
        tarefaExistente.setPrioridade(tarefa.getPrioridade());
        tarefaExistente.setStatus(tarefa.getStatus());

        return repository.save(tarefaExistente);
    }

    public void deletar(Long id) {
        Tarefas tarefa = buscarPorId(id);
        repository.delete(tarefa);
    }
}
