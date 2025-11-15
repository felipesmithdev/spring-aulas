package github.britooo.mocks.service;

import github.britooo.mocks.dto.OrcamentoMapper;
import github.britooo.mocks.dto.OrcamentoRequest;
import github.britooo.mocks.dto.OrcamentoResponse;
import github.britooo.mocks.entity.Orcamento;
import github.britooo.mocks.repository.OrcamentoRepository;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import java.util.Random;

@Service
public class OrcamentoService {

    private final OrcamentoRepository repository;
    private final OrcamentoMapper mapper;

    public OrcamentoService(OrcamentoRepository repository, OrcamentoMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }



    public String gerarCodigo(){
        Random random = new Random();
        String codigo;

        do {
            int numeroCod = random.nextInt(1000000);
            codigo = "COD-" + numeroCod;
        } while(repository.findAll().stream()
                .map(Orcamento::getCodigo)
                .anyMatch(codigo::equals));

        return codigo;
    }

    public List<OrcamentoResponse> listarOrcamentos() {
        return mapper.toListResponses(repository.findAll());
    }

    public OrcamentoResponse buscarPorCodigo(String codigo) {
         Optional<Orcamento> retornar = repository.findByCodigoEqualsIgnoreCase(codigo);
         if (retornar.isEmpty()){
             throw new ResponseStatusException(HttpStatusCode.valueOf(404));
         }
         return mapper.toResponse(retornar.get());
    }

    public OrcamentoResponse criarOrcamento(OrcamentoRequest req) {
        if (req == null){
            throw new ResponseStatusException(HttpStatusCode.valueOf(400));
        }

        String codigo = gerarCodigo();
        Orcamento orc = mapper.toEntity(req, codigo);
        repository.save(orc);

        return mapper.toResponse(orc);
    }
}
