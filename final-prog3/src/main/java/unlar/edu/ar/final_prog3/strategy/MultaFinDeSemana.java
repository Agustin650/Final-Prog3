package unlar.edu.ar.final_prog3.strategy;

import org.springframework.stereotype.Component;

@Component("FIN_DE_SEMANA")
public class MultaFinDeSemana implements MultaStrategy {
    @Override
    public double calcular(int diasAtraso) {
        return (diasAtraso > 0) ? (diasAtraso * 100.0) + 200.0 : 0.0;
    }
}