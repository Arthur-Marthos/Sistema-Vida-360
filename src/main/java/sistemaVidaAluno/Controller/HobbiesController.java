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
import sistemaVidaAluno.Entity.Hobbies;
import sistemaVidaAluno.Service.HobbiesService;

@RestController
@RequestMapping("/hobbies")
@RequiredArgsConstructor
@CrossOrigin("*")
public class HobbiesController {
	 private final HobbiesService service;

	    @PostMapping
	    public Hobbies cadastrar(@RequestBody Hobbies hobbie) {
	        return service.cadastrar(hobbie);
	    }

	    @GetMapping
	    public List<Hobbies> listar() {
	        return service.listar();
	    }

	    @GetMapping("/{id}")
	    public Hobbies buscarPorId(@PathVariable Long id) {
	        return service.buscarPorId(id);
	    }

	    @PutMapping("/{id}")
	    public Hobbies atualizar(
	            @PathVariable Long id,
	            @RequestBody Hobbies hobbie) {
	        return service.atualizar(id, hobbie);
	    }

	    @DeleteMapping("/{id}")
	    public String deletar(@PathVariable Long id) {
	        service.deletar(id);
	        return "Hobbie deletado com sucesso";
	    }
}
