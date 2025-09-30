package school.sptech.exemplo_crud;

import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/musicas")
public class MusicController {
    private final MusicaRepository repository;

    public MusicController(MusicaRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public ResponseEntity< List<Music>> listar(){
        List<Music> all = repository.findAll();

        if (all.isEmpty()){
            return ResponseEntity.status(204).build();
        }

        return ResponseEntity.status(200).body(all);
    }

    @PostMapping
    public ResponseEntity<Music> cadastrar(@RequestBody Music musica){
        
        if (repository.existsByRegistro(musica.getRegistro())){
            return ResponseEntity.status(409).build();
        }
        repository.save(musica);
        return ResponseEntity.status(201).body(musica);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Music> buscarPorId(@PathVariable Integer id){
//        return ResponseEntity.of(repository.findById(id)); // dava pra resumir

        Optional<Music> musicaOpt = repository.findById(id);

        if (musicaOpt.isPresent()){
            return ResponseEntity.status(200).body(musicaOpt.get());
        }

        return ResponseEntity.status(404).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Music> atualizarPorId(@PathVariable Integer id, @RequestBody Music musica){

        if (repository.existsById(id)){
            musica.setId(id);
            Music save = repository.save(musica);
            return ResponseEntity.status(200).body(save);
        }
        return ResponseEntity.status(404).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarPorId (@PathVariable Integer id){
        if (repository.existsById(id)){
            repository.deleteById(id);
            return ResponseEntity.status(204).build();
        }
        return ResponseEntity.status(404).build();
    }

    @GetMapping("/por-titulo")
    public ResponseEntity<List<Music>> buscarPorTitulo(@RequestParam String nome){
        List<Music> musicasEncontradas = repository.findByNomeContainingIgnoreCase(nome);

        if (musicasEncontradas.isEmpty()){
            return ResponseEntity.status(204).build();
        }
        return ResponseEntity.status(200).body(musicasEncontradas);
    }
}
