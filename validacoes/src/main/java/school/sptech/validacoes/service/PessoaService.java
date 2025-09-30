package school.sptech.validacoes.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import school.sptech.validacoes.entidade.Pessoa;
import school.sptech.validacoes.exception.EntidadeConflitoException;
import school.sptech.validacoes.repository.PessoaRepository;

import java.util.List;

@Service // indicar pro spring que é um componente
public class PessoaService {
    private PessoaRepository repository;

    public PessoaService(PessoaRepository repository) {
        this.repository = repository;
    }

    public Pessoa cadastrar(Pessoa pessoa){
        if(repository.existsByCpf(pessoa.getCpf())){
            throw new EntidadeConflitoException(("Conflito no campo CPF"));
        } else {
            repository.save(pessoa);
            return pessoa;
        }
    }

    public List<Pessoa> listar(){
        return repository.findAll();
    }
}
