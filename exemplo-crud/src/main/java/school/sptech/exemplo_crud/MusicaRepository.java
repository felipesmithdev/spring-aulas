package school.sptech.exemplo_crud;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MusicaRepository extends JpaRepository<Music, Integer> {

    /*
    Dynamic finders:
        escreva queries personalizadas
        sem escrever SQL
     */

    List<Music> findByNomeContainingIgnoreCase(String valor);

    boolean existsByRegistro(String valor);
}
