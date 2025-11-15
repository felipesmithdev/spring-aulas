package school.sptech;

public class Calculadora {

    public Double somar(Double a, Double b){
        return a+b;
    }

    public Double subtrair(Double a, Double b){
        return a - b;
    }

    public Double dividir(Double a, Double b){
        if (b == 0){
            throw new IllegalArgumentException("Não pode dividir por zero");
        };
        return a / b;
    }
}
