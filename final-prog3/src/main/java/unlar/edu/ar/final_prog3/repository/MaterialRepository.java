package unlar.edu.ar.final_prog3.repository;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;
import unlar.edu.ar.final_prog3.model.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class MaterialRepository {
    private final Map<String, Material> materiales = new HashMap<>();
    private final Map<Integer, Socio> socios = new HashMap<>();
    private final Map<String, Integer> prestamosActivos = new HashMap<>(); // codigoMaterial -> idSocio

    @PostConstruct
    public void init() {
        // Materiales iniciales
        materiales.put("L001", new Libro("L001", "El Principito", true, "Antoine de Saint-Exupéry"));
        materiales.put("L002", new Libro("L002", "1984", true, "George Orwell"));
        materiales.put("R001", new Revista("R001", "National Geographic", true, 125));
        materiales.put("R002", new Revista("R002", "Muy Interesante", true, 250));

        // Socios iniciales (1 = Regular para que multa de 3 días sea $300.0; 2 = Premium)
        socios.put(1, new SocioRegular(1, "Juan Perez"));
        socios.put(2, new SocioPremium(2, "Maria Gomez"));
    }

    public Material buscarMaterialPorCodigo(String codigo) {
        return materiales.get(codigo);
    }

    public Socio buscarSocioPorId(int id) {
        return socios.get(id);
    }

    public List<Material> obtenerTodosMateriales() {
        return new ArrayList<>(materiales.values());
    }

    public void registrarPrestamo(String codigoMaterial, int idSocio) {
        prestamosActivos.put(codigoMaterial, idSocio);
    }

    public Integer obtenerSocioDePrestamo(String codigoMaterial) {
        return prestamosActivos.get(codigoMaterial);
    }

    public void eliminarPrestamo(String codigoMaterial) {
        prestamosActivos.remove(codigoMaterial);
    }
}