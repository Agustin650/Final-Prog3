package unlar.edu.ar.final_prog3.model;

public class SocioPremium extends Socio {
    public SocioPremium(int id, String nombre) {
        super(id, nombre);
    }

    @Override
    public double aplicarBeneficio(double monto) {
        return monto * 0.50; // 50% de descuento sobre multas
    }
}