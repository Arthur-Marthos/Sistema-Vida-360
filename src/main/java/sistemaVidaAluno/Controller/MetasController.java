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
import sistemaVidaAluno.Entity.Metas;
import sistemaVidaAluno.Service.MetasService;

@RestController
@RequestMapping("/metas")
@RequiredArgsConstructor
@CrossOrigin("*")
public class MetasController {
	private final MetasService service;

    @PostMapping
    public Metas cadastrar(@RequestBody Metas meta) {
        return service.cadastrar(meta);
    }

    @GetMapping
    public List<Metas> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Metas buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Metas atualizar(
            @PathVariable Long id,
            @RequestBody Metas meta) {
        return service.atualizar(id, meta);
    }

    @DeleteMapping("/{id}")
    public String deletar(@PathVariable Long id) {
        service.deletar(id);
        return "Meta deletada com sucesso";
    }
}
