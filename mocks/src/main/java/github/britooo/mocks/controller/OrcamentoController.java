package github.britooo.mocks.controller;

import github.britooo.mocks.dto.OrcamentoRequest;
import github.britooo.mocks.dto.OrcamentoResponse;
import github.britooo.mocks.service.OrcamentoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/orcamentos")
public class OrcamentoController {

    private final OrcamentoService service;

    public OrcamentoController(OrcamentoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<OrcamentoResponse> criar(@RequestBody OrcamentoRequest request) {
        return ResponseEntity.status(200).body(service.criarOrcamento(request));
    }

    @GetMapping("/{codigo}")
    public ResponseEntity<OrcamentoResponse> buscarPorCodigo(@PathVariable String codigo) {
        if (codigo.isBlank()){
            return ResponseEntity.status(400).build();
        }
        OrcamentoResponse res = service.buscarPorCodigo(codigo);
        if (res == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(200).body(res);
    }

    @GetMapping
    public ResponseEntity<List<OrcamentoResponse>> listar() {
        List<OrcamentoResponse> lista = service.listarOrcamentos();

        return lista.isEmpty()
                ? ResponseEntity.noContent().build()
                : ResponseEntity.ok(lista);
    }
}
