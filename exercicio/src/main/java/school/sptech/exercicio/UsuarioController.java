package school.sptech.exercicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private List<Usuario> usuarios;

    public UsuarioController(List<Usuario> usuarios) {
        this.usuarios = new ArrayList<Usuario>();
    }

    @GetMapping
    public ResponseEntity<Object[]> listar(){
        if (usuarios.isEmpty()){
            return ResponseEntity.status(204).build();
        }
        return ResponseEntity.status(200).body(usuarios.toArray());

    }

    @PostMapping
    public ResponseEntity<Object> cadastrar(@RequestBody Usuario u){
        if (u.getEmail() == null || u.getEmail().length() <= 10 || !u.getEmail().contains("@")){
            return ResponseEntity.status(400).build();
        }
        for (Usuario usu: usuarios){
            if(usu.getEmail().equalsIgnoreCase(u.getEmail())){
                return ResponseEntity.status(409).build();
            }
        }
        Integer id = usuarios.isEmpty() ? 1 : usuarios.get(usuarios.size() - 1).getId() + 1;
        u.setId(id);
        usuarios.add(u);
        return ResponseEntity.status(201).body(u);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> buscarPorId(@PathVariable Integer id){

        for (Usuario u: usuarios){
            if (u.getId().equals(id)){
                return ResponseEntity.status(200).body(u);
            }
        }
        return ResponseEntity.status(404).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> atualizarPorId(@PathVariable int id, @RequestBody Usuario u){
        u.setId(id);
        if (u.getEmail() == null || u.getEmail().length() <= 10 || !u.getEmail().contains("@")){
            return ResponseEntity.status(400).build();
        }
        for (int i = 0; i < usuarios.size() ; i++) {
            Usuario usu = usuarios.get(i);

            if(usu.getEmail().equalsIgnoreCase(u.getEmail())){
                if (!usu.getId().equals(u.getId())){
                    return ResponseEntity.status(409).build();
                }
            }
            if (usu.getId().equals(u.getId())){
                usuarios.set(i, u);
                return ResponseEntity.status(200).body(u);
            };
        }
        return ResponseEntity.status(404).build();

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deletarPorId(@PathVariable Integer id){
        if(id == null){
            return ResponseEntity.status(400).build();
        }

        for (int i = 0; i < usuarios.size(); i++) {
            Usuario usuAtual = usuarios.get(i);
            if (usuAtual.getId().equals(id)){
                usuarios.remove(usuAtual);
                return ResponseEntity.status(200).body(usuAtual);
            }
        }
        return ResponseEntity.status(404).build();
    }

}
