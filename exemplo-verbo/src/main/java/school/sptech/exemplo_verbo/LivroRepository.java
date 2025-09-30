package school.sptech.exemplo_verbo;

import org.springframework.data.jpa.repository.JpaRepository;

// Fepository é um padrão para consumir banco
// DAO - direct acess object

public interface LivroRepository extends
        JpaRepository<Livro, Integer> {

}
