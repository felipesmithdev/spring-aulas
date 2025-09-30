package school.sptech.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import school.sptech.demo.Entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

}
