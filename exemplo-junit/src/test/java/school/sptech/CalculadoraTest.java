package school.sptech;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import school.sptech.providers.DividirProvider;

import static org.junit.jupiter.api.Assertions.*;

class CalculadoraTest {

    @Test
    @DisplayName("DEVE SOMAR CORRETAMENTE")
    void deveSomarCorretamente(){
        // arrange -> Given
        Calculadora calculadora = new Calculadora();

        // act -> When
        Double resultado = calculadora.somar(2.0, 3.0);

        // assure -> assert
        Assertions.assertEquals(5.0, resultado);
    }

    @Test
    @DisplayName("DEVE SUBTRAIR CORRETAMENTE")
    void deveSubtrairCorretamente(){
        // given
        Calculadora calculadora = new Calculadora();

        // when
        Double resultado = calculadora.subtrair(10.0, 5.0);

        //  then
        Assertions.assertEquals(5.0, resultado);
    }

    @Nested
    @DisplayName("Metodo dividir")
    class MetodoDividir{

        @ParameterizedTest
        @ArgumentsSource(DividirProvider.class)
        @DisplayName("DEVE DIVIDIR CORRETAMENTE")
        void deveDividirCorretamente(Double a, Double b, Double expected){
            Calculadora calculadora = new Calculadora();

            Double resultado = calculadora.dividir(a, b);

            Assertions.assertEquals(expected, resultado);
        }

        @Test
        @DisplayName("DEVE LANÇAR EXCEPTION QUANDO O VALOR 0")
        void deveLancarExceptionQuandoValorZero(){
            Calculadora calculadora = new Calculadora();

            // when && then
            assertThrows(IllegalArgumentException.class,
                    () -> calculadora.dividir(10.0, 0.0), "Náo pode dividir por zero");

        }
    }



}