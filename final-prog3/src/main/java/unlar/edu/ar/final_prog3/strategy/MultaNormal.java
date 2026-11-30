package unlar.edu.ar.final_prog3.strategy;

import org.springframework.stereotype.Component;

@Component("NORMAL")
public class MultaNormal implements MultaStrategy {
    @Override
    public double calcular(int diasAtraso) {
        return diasAtraso * 100.0;
    }
}