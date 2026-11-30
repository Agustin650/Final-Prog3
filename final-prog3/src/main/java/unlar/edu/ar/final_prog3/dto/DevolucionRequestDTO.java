package unlar.edu.ar.final_prog3.dto;

public class DevolucionRequestDTO {
    private String codigoMaterial;
    private int diasAtraso;
    private String tipoMulta;

    public String getCodigoMaterial() { return codigoMaterial; }
    public void setCodigoMaterial(String codigoMaterial) { this.codigoMaterial = codigoMaterial; }
    public int getDiasAtraso() { return diasAtraso; }
    public void setDiasAtraso(int diasAtraso) { this.diasAtraso = diasAtraso; }
    public String getTipoMulta() { return tipoMulta; }
    public void setTipoMulta(String tipoMulta) { this.tipoMulta = tipoMulta; }
}