package unlar.edu.ar.final_prog3.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class MaterialResponseDTO {
    private String codigo;
    private String titulo;
    private boolean disponible;
    private String autor;
    private Integer numeroEdicion;

    public MaterialResponseDTO(String codigo, String titulo, boolean disponible, String autor, Integer numeroEdicion) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.disponible = disponible;
        this.autor = autor;
        this.numeroEdicion = numeroEdicion;
    }

    public String getCodigo() { return codigo; }
    public String getTitulo() { return titulo; }
    public boolean isDisponible() { return disponible; }
    public String getAutor() { return autor; }
    public Integer getNumeroEdicion() { return numeroEdicion; }
}