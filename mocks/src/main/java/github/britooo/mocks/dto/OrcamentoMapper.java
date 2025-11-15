package github.britooo.mocks.dto;

import github.britooo.mocks.entity.Orcamento;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Random;

@Component
public class OrcamentoMapper {

    public Orcamento toEntity(OrcamentoRequest dto, String codigo){

        Orcamento orc = new Orcamento();
        Double valorTotal;

        orc.setCodigo(codigo);
        orc.setQuantidade(dto.getQuantidade());
        orc.setPrecoUnitario(dto.getPrecoUnitario());

        valorTotal = orc.getPrecoUnitario() * orc.getQuantidade();

        if (orc.getQuantidade() > 10){
            valorTotal = valorTotal - (valorTotal * 0.10);
        }

        orc.setValorTotal(valorTotal);

        return orc;
    }

    public OrcamentoResponse toResponse(Orcamento orc){
        OrcamentoResponse res = new OrcamentoResponse();

        res.setValorTotal(orc.getValorTotal());
        res.setCodigo(orc.getCodigo());

        return res;
    }

    public List<OrcamentoResponse> toListResponses(List<Orcamento> lista){
        return lista.stream()
                .map(this::toResponse)
                .toList();
    }
}
