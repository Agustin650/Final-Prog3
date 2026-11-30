package unlar.edu.ar.final_prog3.strategy;

import org.springframework.stereotype.Component;

@Component("CAMPANIA")
public class MultaCampania implements MultaStrategy {
    @Override
    public double calcular(int diasAtraso) {
        return diasAtraso * 60.0;
    }
}