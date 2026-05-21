package sistemaVidaAluno.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.RequiredArgsConstructor;
import sistemaVidaAluno.Entity.Conquistas;
import sistemaVidaAluno.Service.ConquistasService;

@RestController
@RequestMapping("/conquistas")
@RequiredArgsConstructor
@CrossOrigin("*")
public class ConquistasController {
	private final ConquistasService service;

    @PostMapping
    public Conquistas cadastrar(@RequestBody Conquistas conquista) {
        return service.cadastrar(conquista);
    }

    @GetMapping
    public List<Conquistas> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Conquistas buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Conquistas atualizar(
            @PathVariable Long id,
            @RequestBody Conquistas conquista) {
        return service.atualizar(id, conquista);
    }

    @DeleteMapping("/{id}")
    public String deletar(@PathVariable Long id) {
        service.deletar(id);
        return "Conquista deletada com sucesso";
    }
}
