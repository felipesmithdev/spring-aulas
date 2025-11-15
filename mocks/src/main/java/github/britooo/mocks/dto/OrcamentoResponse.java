package github.britooo.mocks.dto;

public class OrcamentoResponse {

    private String codigo;
    private Double valorTotal;

    public OrcamentoResponse() {
    }

    public Double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(Double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
}