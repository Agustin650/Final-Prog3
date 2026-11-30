package unlar.edu.ar.final_prog3.model;

public class SocioRegular extends Socio {
    public SocioRegular(int id, String nombre) {
        super(id, nombre);
    }

    @Override
    public double aplicarBeneficio(double monto) {
        return monto; // Sin descuento
    }
}