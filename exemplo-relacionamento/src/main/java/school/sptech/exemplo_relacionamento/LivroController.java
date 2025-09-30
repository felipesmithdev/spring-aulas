package school.sptech.exemplo_relacionamento;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/livros")
public class LivroController {

    private final LivroRepository repository;

    public LivroController(LivroRepository repository) {
        this.repository = repository;
    }


    @GetMapping
    public ResponseEntity<List<Livro>> listar(){
        return ResponseEntity.of(Optional.of(repository.findAll()));
    }
}
