package school.sptech.validacoes.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import school.sptech.validacoes.entidade.Pessoa;
import school.sptech.validacoes.repository.PessoaRepository;
import school.sptech.validacoes.service.PessoaService;

import java.util.List;

@RestController
@RequestMapping("/pessoas")
public class PessoaController {
    private final PessoaService service;

    public PessoaController(PessoaService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Pessoa> cadastrar(@Valid @RequestBody Pessoa pessoa){
        service.cadastrar(pessoa);
        return ResponseEntity.status(201).body(pessoa);
    }

    @GetMapping
    public ResponseEntity<List<Pessoa>> listar(){
        List<Pessoa> todos = service.listar();

        if (todos.isEmpty()){
            return ResponseEntity.status(204).build();
        }

        return ResponseEntity.status(200).body(todos);
    }
}
