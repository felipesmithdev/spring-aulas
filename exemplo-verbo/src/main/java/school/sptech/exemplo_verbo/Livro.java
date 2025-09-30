package school.sptech.exemplo_verbo;


import jakarta.persistence.*;
import jakarta.persistence.metamodel.IdentifiableType;

@Entity // reflete uma emtidade de um DB
//@Table(name = "livro")
// isso é para que o java saiba que o nome da tabela é esse nome acima, sem precisar mudar a classe
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

//    @Column(name = "st_titulo")
    private String titulo;
    private String nomeAutor;
    private Double nota;
    private Integer quantidadePagina;

    public Livro() {

    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getNomeAutor() {
        return nomeAutor;
    }

    public void setNomeAutor(String nomeAutor) {
        this.nomeAutor = nomeAutor;
    }

    public Double getNota() {
        return nota;
    }

    public void setNota(Double nota) {
        this.nota = nota;
    }

    public Integer getQuantidadePagina() {
        return quantidadePagina;
    }

    public void setQuantidadePagina(Integer quantidadePagina) {
        this.quantidadePagina = quantidadePagina;
    }
}
