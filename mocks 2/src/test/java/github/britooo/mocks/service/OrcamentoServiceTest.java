package github.britooo.mocks.service;

import github.britooo.mocks.entity.Orcamento;
import github.britooo.mocks.repository.OrcamentoRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
class OrcamentoServiceTest {

    // dublê
    /*
            EXISTEM VARIOS TIPOS DE DUBLÊ
                - MOCK;
                - DUMMY;
                - SPY;
     */
    @InjectMocks // DUBLÊ
    private OrcamentoService service;

    @Mock
    private OrcamentoRepository repository;


    @Test
    @DisplayName("Quando tabela estiver vazia deve retornar lista vazia")
    void deveRetornarListaVazia(){
//        arrange
        List<Orcamento> resultado = new ArrayList<>();

        Mockito.when(repository.findAll())
                .thenReturn(resultado);

//        act
        List<Orcamento> recebido = service.listarOrcamentos();

        Assertions.assertTrue(recebido.isEmpty());
    }

    @Test
    @DisplayName("Quando tabela estiver vazia deve retornar lista vazia")
    void deveRetornarListaComOrcamentosTest(){
//        arrange
        int quantidadeEsperada = 10;
        double precoEsperado = 10.0;
        String codigoEsperado = "ORC-01";

        Orcamento orcamento = new Orcamento();

        orcamento.setQuantidade(quantidadeEsperada);
        orcamento.setPrecoUnitario(precoEsperado);
        orcamento.setCodigo(codigoEsperado);

        List<Orcamento> resultado = new ArrayList<>();

        Mockito.when(repository.findAll())
                .thenReturn(resultado);

//        act
        List<Orcamento> recebido = service.listarOrcamentos();

        Assertions.assertFalse(recebido.isEmpty());
        Assertions.assertEquals(quantidadeEsperada, recebido.get(0).getQuantidade());
    }

//    @Test
//    @DisplayName("Deve retornar mais de um objeto")
//    void deveRetornarMaisDeUmObjeto(){
//        Optional<Orcamento> retorno1 = repository.findByCodigo("111");
//        Optional<Orcamento> retorno2 = repository.findByCodigo("222");
//
//        Mockito.when(repository.findByCodigo("111"))
//                .thenReturn(retorno1);
//    }

}