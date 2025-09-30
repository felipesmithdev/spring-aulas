package school.sptech.exemplo_verbo;

import com.oracle.svm.core.annotate.Delete;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/livros")
public class LivroController {

//     @Autowired //  não é o melhor jeito
    private final LivroRepository repository;

    public LivroController(LivroRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Livro> listar(){
        return repository.findAll();
    }

    @PostMapping
    public Livro cadastrar(@RequestBody Livro livro){
        return repository.save(livro);
    }

    @GetMapping("{id}")
    public Livro buscarPorId(@PathVariable int id){
        Optional<Livro> byId = repository.findById(id);

        if (byId.isPresent()){
            return byId.get();
        }
        return null;
    }

    @DeleteMapping("{id}")
    public String deletar(@PathVariable int id){
        if (repository.existsById(id)){
            repository.deleteById(id);
            return "Removeu pai";
        }
        return "Livro nao encontrado pai";
    }
}
