package school.sptech.demo.Controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import school.sptech.demo.Dto.UsuarioMapper;
import school.sptech.demo.Dto.UsuarioRequestDto;
import school.sptech.demo.Entity.Usuario;
import school.sptech.demo.Dto.UsuarioResponseDto;
import school.sptech.demo.Repository.UsuarioRepository;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioRepository repository;

    public UsuarioController(UsuarioRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public ResponseEntity<List<UsuarioResponseDto>> buscarTodos(){

        List<Usuario> all = repository.findAll();

        if (all.isEmpty()){
            return ResponseEntity.status(204).build();
        }

        return ResponseEntity.status(200).body(UsuarioMapper.toResponseDto(all));
    }


    @PostMapping
    public ResponseEntity<UsuarioResponseDto> cadastrar(@RequestBody UsuarioRequestDto usuario){
        Usuario u = UsuarioMapper.toEntity(usuario);


        Usuario usuarioRegistrado = repository.save(u);

        // resposta
        UsuarioResponseDto resposta = UsuarioMapper.toResponse(u);

        return ResponseEntity.status(201).body(resposta);
    }


}
