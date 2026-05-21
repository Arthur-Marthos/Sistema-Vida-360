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
import sistemaVidaAluno.Entity.Alunos;
import sistemaVidaAluno.Service.AlunosService;

@RestController
@RequestMapping("/alunos")
@RequiredArgsConstructor
@CrossOrigin("*")

public class AlunosController {


    private final AlunosService service;

    @PostMapping
    public Alunos cadastrar(@RequestBody Alunos aluno) {
        return service.cadastrar(aluno);
    }

    @GetMapping
    public List<Alunos> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Alunos buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Alunos atualizar(
            @PathVariable Long id,
            @RequestBody Alunos aluno) {

        return service.atualizar(id, aluno);
    }

    @DeleteMapping("/{id}")
    public String deletar(@PathVariable Long id) {
        service.deletar(id);

        return "Aluno deletado com sucesso";
    }
}